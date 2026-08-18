package br.com.SaldoPlus.Controller;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import br.com.SaldoPlus.DAO.ContaFinanceiraDAO;
import br.com.SaldoPlus.DAO.TransferenciaDAO;
import br.com.SaldoPlus.Model.ContaFinanceiraModel;
import br.com.SaldoPlus.Model.UsuarioModel;

@WebServlet("/ContaFinanceiraController")
public class ContaFinanceiraController extends HttpServlet {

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

		String action = request.getParameter("action");

		try {

			if (action == null || action.equals("listar")) {

				listar(request, response);

			} else if (action.equals("editar")) {

				carregarEdicao(request, response);

			} else {

				response.sendRedirect("DashboardController");
			}

		} catch (Exception e) {

			throw new ServletException(e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		try {

			switch (action) {

			case "adicionar":
				adicionar(request, response);
				break;

			case "editar":
				editar(request, response);
				break;

			case "deletar":
				deletar(request, response);
				break;

			default:
				listar(request, response);
				break;
			}

		} catch (Exception e) {

			throw new ServletException(e);
		}
	}

	private void adicionar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			System.out.println("====================================");
			System.out.println("INICIANDO CADASTRO DE CONTA");

			UsuarioModel usuario = obterUsuario(request);

			System.out.println("Usuário encontrado:");
			System.out.println("CPF: " + usuario.getCPF());
			System.out.println("Nome: " + usuario.getNome());

			ContaFinanceiraModel conta = criarConta(request);

			System.out.println("Dados da conta:");
			System.out.println("Nome: " + conta.getNomeConta());
			System.out.println("Tipo: " + conta.getTipoConta());
			System.out.println("Saldo: " + conta.getSaldoInicial());
			System.out.println("Banco: " + conta.getBanco());
			System.out.println("Ativa: " + conta.isAtiva());

			conta.setUsuarioCPF(usuario.getCPF());

			System.out.println("CPF colocado na conta: " + conta.getUsuarioCPF());

			boolean cadastrada = contaFinanceiraDAO.cadastrar(conta);

			System.out.println("Resultado do DAO: " + cadastrada);

			if (cadastrada) {

				System.out.println("CONTA CADASTRADA COM SUCESSO");
				System.out.println("====================================");

				response.sendRedirect(request.getContextPath() + "/ContaFinanceiraController?action=listar");

			} else {

				System.out.println("DAO RETORNOU FALSE");
				System.out.println("====================================");

				request.setAttribute("erro", "Não foi possível cadastrar a conta. " + "Verifique o console do Tomcat.");

				listar(request, response);
			}

		} catch (Exception e) {

			System.out.println("====================================");
			System.out.println("ERRO AO CADASTRAR CONTA");
			System.out.println("====================================");

			e.printStackTrace();

			request.setAttribute("erro", "Erro ao cadastrar conta: " + e.getMessage());

			try {

				listar(request, response);

			} catch (Exception erroListar) {

				erroListar.printStackTrace();

				throw new ServletException(e);
			}
		}
	}

	private void carregarEdicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		ContaFinanceiraModel conta = contaFinanceiraDAO.buscarPorID(id);

		if (conta != null) {

			request.setAttribute("conta", conta);

			request.getRequestDispatcher("/pages/contas_pgs/editar-conta.jsp").forward(request, response);

		} else {

			response.sendRedirect("ContaFinanceiraController?action=listar");
		}
	}

	private void editar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {

			int id = Integer.parseInt(request.getParameter("id"));

			UsuarioModel usuario = obterUsuario(request);

			if (usuario == null) {
				return;
			}

			ContaFinanceiraModel contaOriginal = contaFinanceiraDAO.buscarPorID(id);

			if (contaOriginal == null) {

				request.setAttribute("erro", "Conta financeira não encontrada.");

				listar(request, response);
				return;
			}

			if (!usuario.getCPF().equals(contaOriginal.getUsuarioCPF())) {

				request.setAttribute("erro", "A conta selecionada não pertence ao usuário.");

				listar(request, response);
				return;
			}

			ContaFinanceiraModel conta = criarConta(request);

			conta.setID_ContaFinanceira(id);

			conta.setUsuarioCPF(usuario.getCPF());

			String saldoParametro = request.getParameter("saldoInicial");

			if (saldoParametro == null || saldoParametro.trim().isEmpty()) {

				conta.setSaldoInicial(contaOriginal.getSaldoInicial());

			}

			boolean atualizado = contaFinanceiraDAO.atualizar(conta);

			if (atualizado) {

				response.sendRedirect(request.getContextPath() + "/ContaFinanceiraController?action=listar");

			} else {

				request.setAttribute("erro", "Não foi possível atualizar a conta.");

				request.setAttribute("conta", conta);

				request.getRequestDispatcher("/pages/contas_pgs/editar-conta.jsp").forward(request, response);
			}

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro", e.getMessage() != null ? e.getMessage() : "Dados inválidos para a conta.");

			request.getRequestDispatcher("/pages/contas_pgs/editar-conta.jsp").forward(request, response);
		}
	}

	private void deletar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			int id = Integer.parseInt(request.getParameter("id"));

			UsuarioModel usuario = obterUsuario(request);

			if (usuario == null) {

				return;
			}

			ContaFinanceiraModel conta = contaFinanceiraDAO.buscarPorID(id);

			if (conta == null) {

				request.setAttribute("erro", "A conta financeira não foi encontrada.");

				listar(request, response);

				return;
			}

			if (!usuario.getCPF().equals(conta.getUsuarioCPF())) {

				request.setAttribute("erro", "A conta selecionada não pertence ao usuário logado.");

				listar(request, response);

				return;
			}

			boolean possuiMovimentacoes = contaFinanceiraDAO.possuiMovimentacoes(id);

			if (possuiMovimentacoes) {

				request.setAttribute("erro",
						"Não é possível excluir esta conta porque " + "existem movimentações vinculadas a ela. "
								+ "Para preservar seu histórico financeiro, "
								+ "desative a conta em vez de excluí-la.");

				listar(request, response);

				return;
			}

			boolean excluida = contaFinanceiraDAO.excluir(id);

			if (excluida) {

				request.setAttribute("sucesso", "Conta financeira excluída com sucesso.");

			} else {

				request.setAttribute("erro", "Não foi possível excluir a conta.");
			}

			listar(request, response);

		} catch (NumberFormatException e) {

			request.setAttribute("erro", "ID da conta inválido.");

			listar(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro", "Ocorreu um erro ao excluir a conta.");

			listar(request, response);
		}
	}

	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		UsuarioModel usuario = obterUsuario(request);

		String cpf = usuario.getCPF();

		ArrayList<ContaFinanceiraModel> listaContas = contaFinanceiraDAO.listar(cpf);

		double totalSaldoAtual = 0.0;

		double maiorSaldoAtual = 0.0;

		double totalContasDigitais = 0.0;

		double totalPoupanca = 0.0;

		boolean primeiraConta = true;

		for (ContaFinanceiraModel conta : listaContas) {

			if (!conta.isAtiva()) {
				continue;
			}

			int idConta = conta.getID_ContaFinanceira();

			double saldoAtual = transferenciaDAO.calcularSaldoAtual(idConta);

			totalSaldoAtual += saldoAtual;

			if (primeiraConta || saldoAtual > maiorSaldoAtual) {

				maiorSaldoAtual = saldoAtual;

				primeiraConta = false;
			}

			if ("Conta Digital".equalsIgnoreCase(conta.getTipoConta())) {

				totalContasDigitais += saldoAtual;
			}

			if ("Poupança".equalsIgnoreCase(conta.getTipoConta())) {

				totalPoupanca += saldoAtual;
			}
		}

		request.setAttribute("listaContas", listaContas);

		request.setAttribute("totalSaldoAtual", totalSaldoAtual);

		request.setAttribute("maiorSaldoAtual", maiorSaldoAtual);

		request.setAttribute("totalContasDigitais", totalContasDigitais);

		request.setAttribute("totalPoupanca", totalPoupanca);

		request.getRequestDispatcher("/pages/contas_pgs/contas.jsp").forward(request, response);
	}

	private ContaFinanceiraModel criarConta(HttpServletRequest request) {

		ContaFinanceiraModel conta = new ContaFinanceiraModel();

		String nome = request.getParameter("nomeConta");

		String tipo = request.getParameter("tipoConta");

		String saldo = request.getParameter("saldoInicial");

		String banco = request.getParameter("banco");

		String ativaParametro = request.getParameter("ativa");

		conta.setNomeConta(nome);
		conta.setTipoConta(tipo);

		if (saldo != null && !saldo.isEmpty()) {

			conta.setSaldoInicial(Double.parseDouble(saldo.replace(",", ".")));
		}

		conta.setBanco(banco);

		if (ativaParametro == null) {

			conta.setAtiva(true);

		} else {

			conta.setAtiva(Boolean.parseBoolean(ativaParametro));
		}

		return conta;
	}

	private UsuarioModel obterUsuario(HttpServletRequest request) throws ServletException {

		HttpSession session = request.getSession(false);

		if (session == null) {

			throw new ServletException("Sessão não encontrada.");
		}

		UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

		if (usuario == null) {

			throw new ServletException("Usuário não autenticado.");
		}

		return usuario;
	}
}