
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

import br.com.SaldoPlus.DAO.ContaFinanceiraDAO;
import br.com.SaldoPlus.DAO.CategoriaDAO;
import br.com.SaldoPlus.DAO.RecorrenciaDAO;
import br.com.SaldoPlus.DAO.TransferenciaDAO;

import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import br.com.SaldoPlus.Model.ContaFinanceiraModel;
import br.com.SaldoPlus.Model.CategoriaModel;
import br.com.SaldoPlus.Model.RecorrenciaModel;
import br.com.SaldoPlus.Model.TransferenciaModel;
import br.com.SaldoPlus.Model.UsuarioModel;

@WebServlet("/TransferenciaController")
public class TransferenciaController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private TransferenciaDAO transferenciaDAO;
	private RecorrenciaDAO recorrenciaDAO;
	private ContaFinanceiraDAO contaFinanceiraDAO;
	private CategoriaDAO categoriaDAO;

	@Override
	public void init() throws ServletException {

		transferenciaDAO = new TransferenciaDAO();
		recorrenciaDAO = new RecorrenciaDAO();
		contaFinanceiraDAO = new ContaFinanceiraDAO();
		categoriaDAO = new CategoriaDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		try {

			if (!usuarioLogado(request)) {
				return;
			}

			if (action == null || action.equals("listar")) {

				listar(request, response);

			} else if (action.equals("novo")) {

				novaMovimentacao(request, response);

			} else if (action.equals("editar")) {

				carregarEdicao(request, response);

			} else if (action.equals("porConta")) {

				listarPorConta(request, response);

			} else if (action.equals("porPeriodo")) {

				listarPorPeriodo(request, response);

			} else if (action.equals("filtro")) {

				filtrarMovimentacoes(request, response);

			} else if (action.equals("relatorioExcel")) {

				gerarRelatorioExcel(request, response);

			} else if (action.equals("saldoAtual")) {

				calcularSaldoAtual(request, response);

			} else if (action.equals("saldoFuturo")) {

				calcularSaldoFuturo(request, response);

			} else if (action.equals("previsao")) {

				abrirPrevisao(request, response);

			} else if (action.equals("calcularPrevisao")) {

				calcularSaldoFuturo(request, response);

			} else if (action.equals("totais")) {

				calcularTotais(request, response);

			} else {

				response.sendRedirect(request.getContextPath() + "/DashboardController");
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		try {

			if (!usuarioLogado(request)) {
				return;
			}

			if ("adicionar".equals(action)) {

				adicionar(request, response);

			} else if ("editar".equals(action)) {

				editar(request, response);

			} else if ("deletar".equals(action)) {

				deletar(request, response);

			} else {

				listar(request, response);
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);
		}
	}

	private boolean usuarioLogado(HttpServletRequest request) throws IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("usuario") == null) {

			request.getSession(true).setAttribute("erro", "É necessário estar logado para acessar esta página.");

			return false;
		}

		return true;
	}

	private UsuarioModel obterUsuario(HttpServletRequest request) {

		HttpSession session = request.getSession(false);

		if (session == null) {
			return null;
		}

		return (UsuarioModel) session.getAttribute("usuario");
	}

	private void novaMovimentacao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		carregarDadosFormulario(request);

		request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request, response);
	}

	private void carregarDadosFormulario(HttpServletRequest request) {

		UsuarioModel usuario = obterUsuario(request);

		if (usuario == null) {
			return;
		}

		String cpfUsuario = usuario.getCPF();

		ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpfUsuario);

		ArrayList<CategoriaModel> categorias = categoriaDAO.listarPorUsuario(cpfUsuario);

		request.setAttribute("listaContas", contas);

		request.setAttribute("listaCategorias", categorias);
	}

	private void adicionar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			TransferenciaModel transferencia = criarTransferencia(request);

			validarConta(request, transferencia);

			validarCategoria(request, transferencia);

			LocalDate hoje = LocalDate.now();

			LocalDate dataMovimentacao = transferencia.getDataTransferencia().toLocalDate();

			String status = transferencia.getStatusTransferencia();

			if ("Na Conta".equalsIgnoreCase(status)) {

				if (dataMovimentacao.isAfter(hoje)) {

					throw new IllegalArgumentException(
							"Movimentações 'Na Conta' " + "devem possuir a data de hoje " + "ou uma data anterior.");
				}

			} else if ("Previsto".equalsIgnoreCase(status)) {

				if (!dataMovimentacao.isAfter(hoje)) {

					throw new IllegalArgumentException("Movimentações 'Previsto' " + "devem possuir uma data futura.");
				}
			}

			if ("Na Conta".equalsIgnoreCase(status)) {

				if (dataMovimentacao.isAfter(hoje)) {

					request.setAttribute("erro",
							"Movimentações 'Na Conta' " + "devem possuir a data de hoje " + "ou uma data anterior.");

					carregarDadosFormulario(request);

					request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request,
							response);

					return;
				}

			} else if ("Previsto".equalsIgnoreCase(status)) {

				if (!dataMovimentacao.isAfter(hoje)) {

					request.setAttribute("erro", "Movimentações 'Previsto' " + "devem possuir uma data futura.");

					carregarDadosFormulario(request);

					request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request,
							response);

					return;
				}

			} else {

				request.setAttribute("erro", "Status de movimentação inválido.");

				carregarDadosFormulario(request);

				request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request, response);

				return;
			}

			if (transferencia.isRecorrente()) {

				int idRecorrencia = cadastrarRecorrencia(request, transferencia.getValorTransferencia());

				if (idRecorrencia <= 0) {

					request.setAttribute("erro", "Não foi possível cadastrar a recorrência.");

					carregarDadosFormulario(request);

					request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request,
							response);

					return;
				}

				transferencia.setRecorrenciaID(idRecorrencia);
			}

			boolean cadastrada = transferenciaDAO.cadastrar(transferencia);

			if (!cadastrada) {

				request.setAttribute("erro", "Não foi possível cadastrar a movimentação.");

				carregarDadosFormulario(request);

				request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request, response);

				return;
			}

			response.sendRedirect(request.getContextPath() + "/TransferenciaController?action=listar");

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro",
					"Não foi possível cadastrar a movimentação. " + "Verifique os dados informados.");

			carregarDadosFormulario(request);

			request.getRequestDispatcher("/pages/movimentacao_pgs/novamovimentacao.jsp").forward(request, response);
		}
	}

	private void carregarEdicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		UsuarioModel usuario = obterUsuario(request);

		if (usuario == null) {
			return;
		}

		if (!transferenciaDAO.pertenceAoUsuario(id, usuario.getCPF())) {

			request.setAttribute("erro", "Essa movimentação não pertence ao usuário logado.");

			listar(request, response);

			return;
		}

		TransferenciaModel transferencia = transferenciaDAO.buscarPorID(id);

		if (transferencia != null) {

			request.setAttribute("transferencia", transferencia);

			carregarDadosFormulario(request);

			request.getRequestDispatcher("/pages/movimentacao_pgs/editarmovimentacao.jsp").forward(request, response);

		} else {

			response.sendRedirect(request.getContextPath() + "/TransferenciaController?action=listar");
		}
	}

	private void editar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {

			int id = Integer.parseInt(request.getParameter("id"));

			TransferenciaModel original = transferenciaDAO.buscarPorID(id);

			if (original == null) {

				request.setAttribute("erro", "Movimentação não encontrada.");

				listar(request, response);

				return;
			}

			TransferenciaModel transferencia = criarTransferencia(request);

			validarCategoria(request, transferencia);

			LocalDate hoje = LocalDate.now();

			LocalDate dataMovimentacao = transferencia.getDataTransferencia().toLocalDate();

			String status = transferencia.getStatusTransferencia();

			if ("Na Conta".equalsIgnoreCase(status)) {

				if (dataMovimentacao.isAfter(hoje)) {

					throw new IllegalArgumentException(
							"Movimentações 'Na Conta' " + "devem possuir a data de hoje " + "ou uma data anterior.");
				}

			} else if ("Previsto".equalsIgnoreCase(status)) {

				if (!dataMovimentacao.isAfter(hoje)) {

					throw new IllegalArgumentException("Movimentações 'Previsto' " + "devem possuir uma data futura.");
				}
			}

			if (original.isRecorrente() && original.getRecorrenciaID() != null
					&& !original.getDataTransferencia().toLocalDate().isAfter(hoje)) {

				recorrenciaDAO.atualizarValor(original.getRecorrenciaID(), transferencia.getValorTransferencia());

				transferencia.setValorTransferencia(original.getValorTransferencia());

				transferencia.setRecorrenciaID(original.getRecorrenciaID());

				transferencia.setRecorrente(true);
			}

			else if (original.isRecorrente() && original.getRecorrenciaID() != null) {

				recorrenciaDAO.atualizarValor(original.getRecorrenciaID(), transferencia.getValorTransferencia());

				transferencia.setRecorrenciaID(original.getRecorrenciaID());

				transferencia.setRecorrente(true);
			}

			transferencia.setID_Transferencia(id);

			boolean atualizado = transferenciaDAO.atualizar(transferencia);

			if (atualizado) {

				response.sendRedirect(request.getContextPath() + "/TransferenciaController?action=listar");

			} else {

				request.setAttribute("erro", "Não foi possível atualizar a movimentação.");

				request.setAttribute("transferencia", transferencia);

				carregarDadosFormulario(request);

				request.getRequestDispatcher("/pages/movimentacao_pgs/editarmovimentacao.jsp").forward(request,
						response);
			}

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro",
					e.getMessage() != null ? e.getMessage() : "Dados inválidos para a movimentação.");

			carregarDadosFormulario(request);

			request.getRequestDispatcher("/pages/movimentacao_pgs/editarmovimentacao.jsp").forward(request, response);
		}
	}

	private void deletar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		boolean excluida = transferenciaDAO.excluir(id);

		UsuarioModel usuario = obterUsuario(request);

		if (usuario == null) {
			return;
		}

		if (!transferenciaDAO.pertenceAoUsuario(id, usuario.getCPF())) {

			request.setAttribute("erro", "Essa movimentação não pertence ao usuário.");

			listar(request, response);

			return;
		}

		if (excluida) {

			response.sendRedirect(request.getContextPath() + "/TransferenciaController?action=listar");

		} else {

			request.setAttribute("erro", "A movimentação não foi excluída.");

			listar(request, response);
		}
	}

	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		UsuarioModel usuario = obterUsuario(request);

		if (usuario == null) {
			return;
		}

		ArrayList<TransferenciaModel> lista = transferenciaDAO.listarPorUsuario(usuario.getCPF());

		request.setAttribute("listaTransferencias", lista);

		carregarDadosFormulario(request);

		request.getRequestDispatcher("/pages/movimentacao_pgs/movimentacoes.jsp").forward(request, response);
	}

	private void listarPorConta(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idConta = Integer.parseInt(request.getParameter("idConta"));

		ArrayList<TransferenciaModel> lista = transferenciaDAO.listarPorConta(idConta);

		request.setAttribute("listaTransferencias", lista);

		request.getRequestDispatcher("/pages/movimentacao_pgs/movimentacoes.jsp").forward(request, response);
	}

	private void listarPorPeriodo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			UsuarioModel usuario = obterUsuario(request);

			if (usuario == null) {
				return;
			}

			String cpfUsuario = usuario.getCPF();

			String idContaParametro = request.getParameter("idConta");

			String dataInicioParametro = request.getParameter("dataInicio");

			String dataFimParametro = request.getParameter("dataFim");

			if (dataInicioParametro == null || dataInicioParametro.isEmpty() || dataFimParametro == null
					|| dataFimParametro.isEmpty()) {

				request.setAttribute("erroFiltro", "Informe a data inicial e a data final.");

				listar(request, response);
				return;
			}

			Date dataInicio = Date.valueOf(dataInicioParametro);

			Date dataFim = Date.valueOf(dataFimParametro);

			ArrayList<TransferenciaModel> lista = new ArrayList<>();

			if (idContaParametro != null && !idContaParametro.isEmpty()) {

				int idConta = Integer.parseInt(idContaParametro);

				ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpfUsuario);

				boolean pertence = false;

				for (ContaFinanceiraModel conta : contas) {

					if (conta.getID_ContaFinanceira() == idConta) {

						pertence = true;
						break;
					}
				}

				if (!pertence) {

					request.setAttribute("erroFiltro", "A conta selecionada não pertence ao usuário.");

					listar(request, response);
					return;
				}

				lista = transferenciaDAO.listarPorPeriodo(idConta, dataInicio, dataFim);

			}

			else {

				ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpfUsuario);

				for (ContaFinanceiraModel conta : contas) {

					ArrayList<TransferenciaModel> listaConta = transferenciaDAO
							.listarPorPeriodo(conta.getID_ContaFinanceira(), dataInicio, dataFim);

					lista.addAll(listaConta);
				}
			}

			request.setAttribute("listaTransferencias", lista);

			carregarDadosFormulario(request);

			request.getRequestDispatcher("/pages/movimentacao_pgs/movimentacoes.jsp").forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erroFiltro", "Não foi possível aplicar o filtro.");

			listar(request, response);
		}
	}

	private void filtrarMovimentacoes(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			UsuarioModel usuario = obterUsuario(request);

			if (usuario == null) {
				return;
			}

			String cpfUsuario = usuario.getCPF();

			String contaParametro = request.getParameter("idConta");

			String tipo = request.getParameter("tipo");

			String status = request.getParameter("status");

			String categoriaParametro = request.getParameter("categoriaId");

			String mesInicio = request.getParameter("mesInicio");

			String mesFim = request.getParameter("mesFim");

			Integer idConta = null;

			if (contaParametro != null && !contaParametro.isEmpty()) {

				idConta = Integer.parseInt(contaParametro);
			}

			Integer categoriaId = null;

			if (categoriaParametro != null && !categoriaParametro.isEmpty()) {

				categoriaId = Integer.parseInt(categoriaParametro);
			}

			if (mesInicio != null && !mesInicio.isEmpty() && mesFim != null && !mesFim.isEmpty()
					&& mesFim.compareTo(mesInicio) < 0) {

				request.setAttribute("erroFiltro", "O mês final não pode ser anterior " + "ao mês inicial.");

				carregarDadosFormulario(request);

				listar(request, response);

				return;
			}

			ArrayList<TransferenciaModel> lista = transferenciaDAO.listarComFiltros(cpfUsuario, idConta, tipo, status,
					categoriaId, mesInicio, mesFim);

			request.setAttribute("listaTransferencias", lista);

			carregarDadosFormulario(request);

			request.setAttribute("filtroConta", contaParametro);

			request.setAttribute("filtroTipo", tipo);

			request.setAttribute("filtroStatus", status);

			request.setAttribute("filtroCategoria", categoriaParametro);

			request.setAttribute("filtroMesInicio", mesInicio);

			request.setAttribute("filtroMesFim", mesFim);

			request.getRequestDispatcher("/pages/movimentacao_pgs/movimentacoes.jsp").forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erroFiltro", "Não foi possível aplicar os filtros.");

			carregarDadosFormulario(request);

			listar(request, response);
		}
	}

	private void calcularSaldoAtual(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idConta = Integer.parseInt(request.getParameter("idConta"));

		double saldo = transferenciaDAO.calcularSaldoAtual(idConta);

		request.setAttribute("saldoAtual", saldo);

		request.getRequestDispatcher("/pages/dashboard_pgs/dashboard.jsp").forward(request, response);
	}

	private void calcularSaldoFuturo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			HttpSession session = request.getSession(false);

			if (session == null || session.getAttribute("usuario") == null) {

				response.sendRedirect(request.getContextPath() + "/pages/usuario_pgs/acesso.jsp");

				return;
			}

			UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

			String cpfUsuario = usuario.getCPF();

			ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpfUsuario);

			request.setAttribute("listaContas", contas);

			String idContaParametro = request.getParameter("idConta");

			String dataParametro = request.getParameter("dataFinal");

			if (dataParametro == null || dataParametro.isEmpty()) {

				request.setAttribute("erro", "Informe uma data para calcular a previsão.");

				request.getRequestDispatcher("/pages/previsao_pgs/previsao.jsp").forward(request, response);

				return;
			}

			Date dataFinal = Date.valueOf(dataParametro);
			LocalDate hoje = LocalDate.now();

			LocalDate inicioProximoMes = hoje.plusMonths(1).withDayOfMonth(1);

			LocalDate inicioMesSeguinte = hoje.plusMonths(2).withDayOfMonth(1);

			Date dataProximoMes = Date.valueOf(inicioProximoMes.withDayOfMonth(inicioProximoMes.lengthOfMonth()));

			Date dataMesSeguinte = Date.valueOf(inicioMesSeguinte.withDayOfMonth(inicioMesSeguinte.lengthOfMonth()));

			double saldoAtual = 0.0;

			double entradasPrevistas = 0.0;

			double saidasPrevistas = 0.0;

			double saldoFuturo = 0.0;

			double saldoProximoMes = 0.0;

			double saldoMesSeguinte = 0.0;

			ArrayList<TransferenciaModel> movimentacoes = new ArrayList<>();

			if (idContaParametro == null || idContaParametro.isEmpty()) {

				for (ContaFinanceiraModel conta : contas) {

					int idConta = conta.getID_ContaFinanceira();

					TransferenciaDAO.PrevisaoResultado resultado = transferenciaDAO.calcularPrevisao(idConta,
							dataFinal);

					TransferenciaDAO.PrevisaoResultado resultadoProximoMes = transferenciaDAO.calcularPrevisao(idConta,
							dataProximoMes);

					TransferenciaDAO.PrevisaoResultado resultadoMesSeguinte = transferenciaDAO.calcularPrevisao(idConta,
							dataMesSeguinte);

					saldoAtual += resultado.getSaldoAtual();

					entradasPrevistas += resultado.getEntradasPrevistas();

					saidasPrevistas += resultado.getSaidasPrevistas();

					saldoFuturo += resultado.getSaldoFuturo();

					saldoProximoMes += resultadoProximoMes.getSaldoFuturo();

					saldoMesSeguinte += resultadoMesSeguinte.getSaldoFuturo();

					movimentacoes.addAll(resultado.getMovimentacoes());
				}

			} else {

				int idConta = Integer.parseInt(idContaParametro);

				boolean contaPertence = false;

				for (ContaFinanceiraModel conta : contas) {

					if (conta.getID_ContaFinanceira() == idConta) {

						contaPertence = true;

						break;
					}
				}

				if (!contaPertence) {

					request.setAttribute("erro", "A conta selecionada não pertence ao usuário.");

					request.getRequestDispatcher("/pages/previsao_pgs/previsao.jsp").forward(request, response);

					return;
				}

				TransferenciaDAO.PrevisaoResultado resultado = transferenciaDAO.calcularPrevisao(idConta, dataFinal);

				TransferenciaDAO.PrevisaoResultado resultadoProximoMes = transferenciaDAO.calcularPrevisao(idConta,
						dataProximoMes);

				TransferenciaDAO.PrevisaoResultado resultadoMesSeguinte = transferenciaDAO.calcularPrevisao(idConta,
						dataMesSeguinte);

				saldoAtual = resultado.getSaldoAtual();

				entradasPrevistas = resultado.getEntradasPrevistas();

				saidasPrevistas = resultado.getSaidasPrevistas();

				saldoFuturo = resultado.getSaldoFuturo();

				saldoProximoMes = resultadoProximoMes.getSaldoFuturo();

				saldoMesSeguinte = resultadoMesSeguinte.getSaldoFuturo();

				movimentacoes.addAll(resultado.getMovimentacoes());
			}

			request.setAttribute("saldoAtual", saldoAtual);

			request.setAttribute("entradasPrevistas", entradasPrevistas);

			request.setAttribute("saidasPrevistas", saidasPrevistas);

			request.setAttribute("saldoFuturo", saldoFuturo);

			request.setAttribute("saldoProximoMes", saldoProximoMes);

			request.setAttribute("saldoMesSeguinte", saldoMesSeguinte);

			request.setAttribute("movimentacoesPrevisao", movimentacoes);

			request.setAttribute("idContaSelecionada",
					idContaParametro != null && !idContaParametro.isEmpty() ? Integer.parseInt(idContaParametro) : 0);

			request.setAttribute("dataSelecionada", dataFinal);

			request.setAttribute("saldoAtual", saldoAtual);

			request.setAttribute("entradasPrevistas", entradasPrevistas);

			request.setAttribute("saidasPrevistas", saidasPrevistas);

			request.setAttribute("saldoFuturo", saldoFuturo);

			request.setAttribute("movimentacoesPrevisao", movimentacoes);

			request.setAttribute("idContaSelecionada",
					idContaParametro != null && !idContaParametro.isEmpty() ? Integer.parseInt(idContaParametro) : 0);

			request.setAttribute("dataSelecionada", dataFinal);

			request.getRequestDispatcher("/pages/previsao_pgs/previsao.jsp").forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro", "Não foi possível calcular a previsão.");

			carregarDadosFormulario(request);

			request.getRequestDispatcher("/pages/previsao_pgs/previsao.jsp").forward(request, response);
		}
	}

	private void calcularTotais(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idConta = Integer.parseInt(request.getParameter("idConta"));

		double entradas = transferenciaDAO.totalEntradas(idConta);

		double saidas = transferenciaDAO.totalSaidas(idConta);

		request.setAttribute("totalEntradas", entradas);

		request.setAttribute("totalSaidas", saidas);

		request.getRequestDispatcher("/pages/dashboard_pgs/dashboard.jsp").forward(request, response);
	}

	private TransferenciaModel criarTransferencia(HttpServletRequest request) {

		TransferenciaModel transferencia = new TransferenciaModel();

		int contaFinanceiraID = Integer.parseInt(request.getParameter("contaFinanceiraID"));

		int categoriaID = Integer.parseInt(request.getParameter("categoriaID"));

		String recorrenciaParametro = request.getParameter("recorrenciaID");

		String tipoTransferencia = request.getParameter("tipoTransferencia");

		String statusTransferencia = request.getParameter("statusTransferencia");

		double valorTransferencia = Double.parseDouble(request.getParameter("valorTransferencia"));

		Date dataTransferencia = Date.valueOf(request.getParameter("dataTransferencia"));

		boolean recorrente = Boolean.parseBoolean(request.getParameter("recorrente"));

		String descTransferencia = request.getParameter("descTransferencia");

		transferencia.setContaFinanceiraID(contaFinanceiraID);

		transferencia.setCategoriaID(categoriaID);

		if (recorrenciaParametro != null && !recorrenciaParametro.isEmpty()) {

			transferencia.setRecorrenciaID(Integer.parseInt(recorrenciaParametro));

		} else {

			transferencia.setRecorrenciaID(null);
		}

		transferencia.setTipoTransferencia(tipoTransferencia);

		transferencia.setStatusTransferencia(statusTransferencia);

		transferencia.setValorTransferencia(valorTransferencia);

		transferencia.setDataTransferencia(dataTransferencia);

		transferencia.setRecorrente(recorrente);

		transferencia.setDescTransferencia(descTransferencia);

		return transferencia;
	}

	private void abrirPrevisao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("usuario") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/usuario_pgs/acesso.jsp");

			return;
		}

		UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

		String cpfUsuario = usuario.getCPF();

		ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpfUsuario);

		request.setAttribute("listaContas", contas);

		request.getRequestDispatcher("/pages/previsao_pgs/previsao.jsp").forward(request, response);
	}

	private int cadastrarRecorrencia(HttpServletRequest request, double valorInicial) {

		String frequencia = request.getParameter("frequencia");

		String dataInicio = request.getParameter("dataTransferencia");

		String tipoRecorrencia = request.getParameter("tipoRecorrencia");

		String dataFim = request.getParameter("dataFim");

		String repeticoesParametro = request.getParameter("repeticoes");

		if (frequencia == null || frequencia.trim().isEmpty()) {

			throw new IllegalArgumentException("Informe a frequência da recorrência.");
		}

		if (tipoRecorrencia == null || tipoRecorrencia.trim().isEmpty()) {

			throw new IllegalArgumentException("Informe o tipo de recorrência.");
		}

		int repeticoes = 0;

		if ("fixo".equalsIgnoreCase(tipoRecorrencia)) {

			dataFim = null;

			repeticoes = 0;
		}

		else if ("dataFim".equalsIgnoreCase(tipoRecorrencia)) {

			if (dataFim == null || dataFim.trim().isEmpty()) {

				throw new IllegalArgumentException("Informe a data de fim da recorrência.");
			}

			repeticoes = 0;
		}

		else if ("repeticoes".equalsIgnoreCase(tipoRecorrencia)) {

			dataFim = null;

			if (repeticoesParametro == null || repeticoesParametro.trim().isEmpty()) {

				throw new IllegalArgumentException("Informe o número de repetições.");
			}

			repeticoes = Integer.parseInt(repeticoesParametro);

			if (repeticoes < 1) {

				throw new IllegalArgumentException("O número de repetições deve ser maior que zero.");
			}
		}

		else {

			throw new IllegalArgumentException("Tipo de recorrência inválido.");
		}

		RecorrenciaModel recorrencia = new RecorrenciaModel(frequencia, dataInicio, dataFim, repeticoes, valorInicial);

		return recorrenciaDAO.cadastrar(recorrencia);
	}

	private void validarConta(HttpServletRequest request, TransferenciaModel transferencia) {

		UsuarioModel usuario = obterUsuario(request);

		if (usuario == null) {

			throw new IllegalArgumentException("Usuário não autenticado.");
		}

		ContaFinanceiraModel conta = contaFinanceiraDAO.buscarPorID(transferencia.getContaFinanceiraID());

		if (conta == null) {

			throw new IllegalArgumentException("A conta selecionada não existe.");
		}

		if (!usuario.getCPF().equals(conta.getUsuarioCPF())) {

			throw new IllegalArgumentException("A conta selecionada não pertence ao usuário.");
		}
	}

	private void validarCategoria(HttpServletRequest request, TransferenciaModel transferencia) {

		CategoriaModel categoria = categoriaDAO.buscarID(transferencia.getCategoriaID());

		if (categoria == null) {

			throw new IllegalArgumentException("A categoria selecionada não existe.");
		}

		UsuarioModel usuario = obterUsuario(request);

		if (usuario == null) {

			throw new IllegalArgumentException("Usuário não autenticado.");
		}

		if (!usuario.getCPF().equals(categoria.getUsuarioCPF())) {

			throw new IllegalArgumentException("A categoria selecionada não pertence ao usuário.");
		}

		String tipoMovimentacao = normalizarTipo(transferencia.getTipoTransferencia());

		String tipoCategoria = normalizarTipo(categoria.getTipoCategoria());

		if ("entrada".equals(tipoMovimentacao) && !"entrada".equals(tipoCategoria)) {

			throw new IllegalArgumentException(
					"Uma movimentação de Entrada deve utilizar " + "uma categoria de Entrada.");
		}

		if ("saida".equals(tipoMovimentacao) && !"saida".equals(tipoCategoria)) {

			throw new IllegalArgumentException("Uma movimentação de Saída deve utilizar " + "uma categoria de Saída.");
		}
	}

	private String normalizarTipo(String texto) {

		if (texto == null) {
			return "";
		}

		return java.text.Normalizer.normalize(texto, java.text.Normalizer.Form.NFD)
				.replaceAll("\\p{InCombiningDiacriticalMarks}+", "").trim().toLowerCase();
	}

	private void gerarRelatorioExcel(HttpServletRequest request, HttpServletResponse response) throws IOException {

		try {

			UsuarioModel usuario = obterUsuario(request);

			if (usuario == null) {

				response.sendRedirect(request.getContextPath() + "/pages/usuario_pgs/acesso.jsp");

				return;
			}

			String cpfUsuario = usuario.getCPF();

			/*
			 * ===================================================== FILTROS DA PÁGINA
			 * =====================================================
			 */

			String contaParametro = request.getParameter("idConta");

			String tipo = request.getParameter("tipo");

			String status = request.getParameter("status");

			String categoriaParametro = request.getParameter("categoriaId");

			String mesInicio = request.getParameter("mesInicio");

			String mesFim = request.getParameter("mesFim");

			Integer idConta = null;

			if (contaParametro != null && !contaParametro.isEmpty()) {

				idConta = Integer.parseInt(contaParametro);
			}

			Integer categoriaId = null;

			if (categoriaParametro != null && !categoriaParametro.isEmpty()) {

				categoriaId = Integer.parseInt(categoriaParametro);
			}

			/*
			 * Impede intervalo inválido.
			 */

			if (mesInicio != null && !mesInicio.isEmpty() && mesFim != null && !mesFim.isEmpty()
					&& mesFim.compareTo(mesInicio) < 0) {

				response.sendError(HttpServletResponse.SC_BAD_REQUEST,
						"O mês final não pode ser anterior ao mês inicial.");

				return;
			}

			/*
			 * ===================================================== BUSCA AS MOVIMENTAÇÕES
			 * FILTRADAS =====================================================
			 */

			ArrayList<TransferenciaModel> lista = transferenciaDAO.listarComFiltros(cpfUsuario, idConta, tipo, status,
					categoriaId, mesInicio, mesFim);

			/*
			 * ===================================================== CONTAS E CATEGORIAS
			 * =====================================================
			 */

			ArrayList<ContaFinanceiraModel> contas = contaFinanceiraDAO.listar(cpfUsuario);

			ArrayList<CategoriaModel> categorias = categoriaDAO.listarPorUsuario(cpfUsuario);

			Map<Integer, String> nomesContas = new HashMap<>();

			for (ContaFinanceiraModel conta : contas) {

				nomesContas.put(conta.getID_ContaFinanceira(), conta.getNomeConta());
			}

			Map<Integer, String> nomesCategorias = new HashMap<>();

			for (CategoriaModel categoria : categorias) {

				nomesCategorias.put(categoria.getID_Categoria(), categoria.getNomeCategoria());
			}

			/*
			 * ===================================================== CRIA O ARQUIVO
			 * =====================================================
			 */

			try (Workbook workbook = new XSSFWorkbook()) {

				Sheet sheet = workbook.createSheet("Movimentações");

				/*
				 * ESTILO DO CABEÇALHO
				 */

				Font fonteCabecalho = workbook.createFont();

				fonteCabecalho.setBold(true);

				CellStyle estiloCabecalho = workbook.createCellStyle();

				estiloCabecalho.setFont(fonteCabecalho);

				estiloCabecalho.setAlignment(HorizontalAlignment.CENTER);

				estiloCabecalho.setBorderBottom(BorderStyle.THIN);

				/*
				 * ESTILO DOS VALORES
				 */

				CellStyle estiloValor = workbook.createCellStyle();

				DataFormat formato = workbook.createDataFormat();

				estiloValor.setDataFormat(formato.getFormat("\"R$\" #,##0.00"));

				/*
				 * ================================================= TÍTULO
				 * =================================================
				 */

				Row titulo = sheet.createRow(0);

				titulo.createCell(0).setCellValue("RELATÓRIO DE MOVIMENTAÇÕES - SALDO+");

				/*
				 * ================================================= FILTROS UTILIZADOS
				 * =================================================
				 */

				Row periodoInicial = sheet.createRow(1);

				periodoInicial.createCell(0).setCellValue("Mês inicial");

				periodoInicial.createCell(1)
						.setCellValue(mesInicio == null || mesInicio.isEmpty() ? "Todos" : mesInicio);

				Row periodoFinal = sheet.createRow(2);

				periodoFinal.createCell(0).setCellValue("Mês final");

				periodoFinal.createCell(1).setCellValue(mesFim == null || mesFim.isEmpty() ? "Todos" : mesFim);

				/*
				 * ================================================= CABEÇALHO DA TABELA
				 * =================================================
				 */

				Row cabecalho = sheet.createRow(4);

				String[] colunas = { "Data", "Descrição", "Tipo", "Conta", "Categoria", "Status", "Recorrente",
						"Valor" };

				for (int i = 0; i < colunas.length; i++) {

					Cell cell = cabecalho.createCell(i);

					cell.setCellValue(colunas[i]);

					cell.setCellStyle(estiloCabecalho);
				}

				/*
				 * ================================================= DADOS
				 * =================================================
				 */

				int linha = 5;

				double totalEntradas = 0.0;
				double totalSaidas = 0.0;

				for (TransferenciaModel transferencia : lista) {

					Row row = sheet.createRow(linha++);

					row.createCell(0)
							.setCellValue(transferencia.getDataTransferencia() != null
									? transferencia.getDataTransferencia().toString()
									: "");

					row.createCell(1)
							.setCellValue(transferencia.getDescTransferencia() != null
									&& !transferencia.getDescTransferencia().isEmpty()
											? transferencia.getDescTransferencia()
											: "Sem descrição");

					String tipoMovimentacao = transferencia.getTipoTransferencia();

					row.createCell(2).setCellValue("Entrada".equalsIgnoreCase(tipoMovimentacao) ? "Entrada" : "Saída");

					row.createCell(3).setCellValue(nomesContas.getOrDefault(transferencia.getContaFinanceiraID(), "-"));

					row.createCell(4).setCellValue(nomesCategorias.getOrDefault(transferencia.getCategoriaID(), "-"));

					row.createCell(5).setCellValue(transferencia.getStatusTransferencia());

					row.createCell(6).setCellValue(transferencia.isRecorrente() ? "Sim" : "Não");

					Cell valor = row.createCell(7);

					valor.setCellValue(transferencia.getValorTransferencia());

					valor.setCellStyle(estiloValor);

					/*
					 * TOTAIS
					 */

					if ("Entrada".equalsIgnoreCase(tipoMovimentacao)) {

						totalEntradas += transferencia.getValorTransferencia();

					} else {

						totalSaidas += transferencia.getValorTransferencia();
					}
				}

				/*
				 * ================================================= RESUMO
				 * =================================================
				 */

				int linhaResumo = linha + 1;

				Row entradaRow = sheet.createRow(linhaResumo);

				entradaRow.createCell(0).setCellValue("Total de Entradas");

				Cell entradaValor = entradaRow.createCell(1);

				entradaValor.setCellValue(totalEntradas);

				entradaValor.setCellStyle(estiloValor);

				Row saidaRow = sheet.createRow(linhaResumo + 1);

				saidaRow.createCell(0).setCellValue("Total de Saídas");

				Cell saidaValor = saidaRow.createCell(1);

				saidaValor.setCellValue(totalSaidas);

				saidaValor.setCellStyle(estiloValor);

				Row saldoRow = sheet.createRow(linhaResumo + 2);

				saldoRow.createCell(0).setCellValue("Saldo Líquido");

				Cell saldoValor = saldoRow.createCell(1);

				saldoValor.setCellValue(totalEntradas - totalSaidas);

				saldoValor.setCellStyle(estiloValor);

				/*
				 * ================================================= AJUSTA LARGURA
				 * =================================================
				 */

				for (int i = 0; i < colunas.length; i++) {

					sheet.autoSizeColumn(i);
				}

				/*
				 * ================================================= DOWNLOAD
				 * =================================================
				 */

				response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

				response.setHeader("Content-Disposition", "attachment; filename=\"relatorio_movimentacoes.xlsx\"");

				try (OutputStream out = response.getOutputStream()) {

					workbook.write(out);

					out.flush();
				}
			}

		} catch (Exception e) {

			e.printStackTrace();

			if (!response.isCommitted()) {

				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Não foi possível gerar o relatório.");
			}
		}
	}

}
