package br.com.SaldoPlus.Controller;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

import br.com.SaldoPlus.DAO.ContaFinanceiraDAO;
import br.com.SaldoPlus.DAO.TransferenciaDAO;
import br.com.SaldoPlus.Model.ContaFinanceiraModel;
import br.com.SaldoPlus.Model.TransferenciaModel;
import br.com.SaldoPlus.Model.UsuarioModel;

@WebServlet("/DashboardController")
public class DashboardController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private ContaFinanceiraDAO contaFinanceiraDAO;
	private TransferenciaDAO transferenciaDAO;

	@Override
	public void init() throws ServletException {

		contaFinanceiraDAO = new ContaFinanceiraDAO();
		transferenciaDAO = new TransferenciaDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			HttpSession session = request.getSession(false);

			if (session == null) {

				response.sendRedirect("login.jsp");

				return;
			}

			UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

			if (usuario == null) {

				response.sendRedirect("login.jsp");

				return;
			}

			String cpf = usuario.getCPF();

			ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpf);

			Map<Integer, Double> saldosContas = new HashMap<>();

			for (ContaFinanceiraModel conta : contas) {

				int idConta = conta.getID_ContaFinanceira();

				double saldoConta = transferenciaDAO.calcularSaldoAtual(idConta);

				saldosContas.put(idConta, saldoConta);
			}

			request.setAttribute("saldosContas", saldosContas);

			request.setAttribute("contas", contas);

			LocalDate hoje = LocalDate.now();

			Date inicioMes = Date.valueOf(hoje.withDayOfMonth(1));

			Date fimMes = Date.valueOf(hoje.withDayOfMonth(hoje.lengthOfMonth()));

			double saldoAtual = 0.0;

			double entradasMes = 0.0;

			double saidasMes = 0.0;

			double saldoFuturo = 0.0;

			for (ContaFinanceiraModel conta : contas) {

				int idConta = conta.getID_ContaFinanceira();

				saldoAtual += transferenciaDAO.calcularSaldoAtual(idConta);

				entradasMes += calcularEntradasMes(idConta, inicioMes, fimMes);

				saidasMes += calcularSaidasMes(idConta, inicioMes, fimMes);
			}

			LocalDate dataFutura = hoje.plusMonths(3);

			Date fimPrevisao = Date.valueOf(dataFutura);

			for (ContaFinanceiraModel conta : contas) {

				int idConta = conta.getID_ContaFinanceira();

				saldoFuturo += transferenciaDAO.calcularSaldoFuturo(idConta, fimPrevisao);
			}

			ArrayList<String> graficoMeses = new ArrayList<>();

			ArrayList<Double> graficoValores = new ArrayList<>();

			String[] nomesMeses = { "Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov",
					"Dez" };

			for (int i = 0; i <= 4; i++) {

				LocalDate mes = hoje.plusMonths(i);

				LocalDate ultimoDiaMes = mes.withDayOfMonth(mes.lengthOfMonth());

				Date fimDoMes = Date.valueOf(ultimoDiaMes);

				double saldoMes = 0.0;

				for (ContaFinanceiraModel conta : contas) {

					int idConta = conta.getID_ContaFinanceira();

					TransferenciaDAO.PrevisaoResultado resultado = transferenciaDAO.calcularPrevisao(idConta, fimDoMes);

					saldoMes += resultado.getSaldoFuturo();
				}

				graficoMeses.add(nomesMeses[mes.getMonthValue() - 1]);

				graficoValores.add(saldoMes);
			}

			request.setAttribute("graficoMeses", graficoMeses);

			request.setAttribute("graficoValores", graficoValores);

			request.setAttribute("graficoMeses", graficoMeses);

			request.setAttribute("graficoValores", graficoValores);

			request.setAttribute("saldoAtual", saldoAtual);

			request.setAttribute("entradasMes", entradasMes);

			request.setAttribute("saidasMes", saidasMes);

			request.setAttribute("saldoFuturo", saldoFuturo);

			ArrayList<TransferenciaModel> movimentacoes = new ArrayList<>();

			for (ContaFinanceiraModel conta : contas) {

				ArrayList<TransferenciaModel> listaConta = transferenciaDAO
						.listarPorConta(conta.getID_ContaFinanceira());

				movimentacoes.addAll(listaConta);
			}

			request.setAttribute("proximasMovimentacoes", movimentacoes);

			request.getRequestDispatcher("pages/dashboard_pgs/dashboard.jsp").forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException("Erro ao carregar o Dashboard.", e);
		}
	}

	private double calcularEntradasMes(int idConta, Date inicio, Date fim) {

		double total = 0.0;

		ArrayList<TransferenciaModel> lista = transferenciaDAO.listarPorPeriodo(idConta, inicio, fim);

		Date hoje = Date.valueOf(LocalDate.now());

		for (TransferenciaModel transferencia : lista) {

			String tipo = transferencia.getTipoTransferencia();

			String status = transferencia.getStatusTransferencia();

			Date data = transferencia.getDataTransferencia();

			boolean realizada = "Na Conta".equalsIgnoreCase(status)
					|| ("Previsto".equalsIgnoreCase(status) && data != null && !data.after(hoje));

			if ("Entrada".equalsIgnoreCase(tipo) && realizada) {

				total += transferencia.getValorTransferencia();
			}
		}

		return total;
	}

	private double calcularSaidasMes(int idConta, Date inicio, Date fim) {

		double total = 0.0;

		ArrayList<TransferenciaModel> lista = transferenciaDAO.listarPorPeriodo(idConta, inicio, fim);

		Date hoje = Date.valueOf(LocalDate.now());

		for (TransferenciaModel transferencia : lista) {

			String tipo = transferencia.getTipoTransferencia();

			String status = transferencia.getStatusTransferencia();

			Date data = transferencia.getDataTransferencia();

			boolean realizada = "Na Conta".equalsIgnoreCase(status)
					|| ("Previsto".equalsIgnoreCase(status) && data != null && !data.after(hoje));

			if ("Saida".equalsIgnoreCase(tipo) && realizada) {

				total += transferencia.getValorTransferencia();
			}
		}

		return total;
	}

}