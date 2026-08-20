package br.com.SaldoPlus.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import br.com.SaldoPlus.DAO.UsuarioDAO;
import br.com.SaldoPlus.Model.UsuarioModel;

@WebServlet("/UsuarioController")
public class UsuarioController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private UsuarioDAO usuarioDAO;

	private static final String ACESSO = "/pages/usuario_pgs/acesso.jsp";

	private static final String CADASTRO = "/pages/usuario_pgs/cadastro.jsp";

	@Override
	public void init() throws ServletException {

		usuarioDAO = new UsuarioDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		try {

			if (action == null || action.equals("login")) {

				request.getRequestDispatcher(ACESSO).forward(request, response);

			} else if (action.equals("cadastro")) {

				request.getRequestDispatcher(CADASTRO).forward(request, response);

			} else if (action.equals("sair")) {

				sair(request, response);

			} else {

				response.sendRedirect(request.getContextPath() + ACESSO);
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

			if ("cadastrar".equals(action)) {

				cadastrar(request, response);

			} else if ("login".equals(action)) {

				login(request, response);

			} else if ("atualizar".equals(action)) {

				atualizar(request, response);

			} else if ("excluir".equals(action)) {

				excluir(request, response);

			} else {

				response.sendRedirect(request.getContextPath() + ACESSO);
			}

		} catch (Exception e) {

			throw new ServletException(e);
		}
	}

	private void cadastrar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String cpf = request.getParameter("cpf");

		if (cpf == null) {
			cpf = "";
		}

		cpf = cpf.replaceAll("\\D", "");

		String nome = request.getParameter("nome");

		String email = request.getParameter("email");

		String senha = request.getParameter("senha");

		String confirmarSenha = request.getParameter("confirmarSenha");

		if (senha == null || !senha.equals(confirmarSenha)) {

			request.setAttribute("erro", "As senhas não coincidem.");

			request.getRequestDispatcher(CADASTRO).forward(request, response);

			return;
		}

		if (cpf.length() != 11) {

			request.setAttribute("erro", "O CPF deve possuir 11 dígitos.");

			request.getRequestDispatcher(CADASTRO).forward(request, response);

			return;
		}

		if (usuarioDAO.existeCPF(cpf)) {

			request.setAttribute("erro", "Este CPF já está cadastrado.");

			request.getRequestDispatcher("/pages/usuario_pgs/cadastro.jsp").forward(request, response);

			return;
		}

		UsuarioModel usuario = new UsuarioModel();

		usuario.setCPF(cpf);
		usuario.setNome(nome);
		usuario.setEmail(email);
		usuario.setSenha(senha);

		boolean cadastrado = usuarioDAO.cadastrar(usuario);

		if (cadastrado) {

			request.setAttribute("sucesso",
					"Cadastro realizado com sucesso! Agora você já pode entrar na sua conta.");

			request.getRequestDispatcher(ACESSO).forward(request, response);

		} else {

			request.setAttribute("erro", "Não foi possível realizar o cadastro. Verifique se o CPF ou e-mail "
					+ "já estão cadastrados.");

			request.getRequestDispatcher(CADASTRO).forward(request, response);
		}
	}

	private void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String email = request.getParameter("email");

		String senha = request.getParameter("senha");

		UsuarioModel usuario = usuarioDAO.login(email, senha);

		if (usuario != null) {

			HttpSession session = request.getSession();

			session.setAttribute("usuario", usuario);

			response.sendRedirect(request.getContextPath() + "/DashboardController");

		} else {

			request.setAttribute("erro", "E-mail ou senha inválidos.");

			request.getRequestDispatcher(ACESSO).forward(request, response);
		}
	}

	private void atualizar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String cpf = request.getParameter("cpf");

		String nome = request.getParameter("nome");

		String email = request.getParameter("email");

		String senha = request.getParameter("senha");

		UsuarioModel usuario = new UsuarioModel();

		usuario.setCPF(cpf);
		usuario.setNome(nome);
		usuario.setEmail(email);
		usuario.setSenha(senha);

		boolean atualizado = usuarioDAO.atualizar(usuario);

		if (atualizado) {

			HttpSession session = request.getSession();

			session.setAttribute("usuario", usuario);

			request.setAttribute("sucesso", "Dados atualizados com sucesso.");

			request.getRequestDispatcher(ACESSO).forward(request, response);

		} else {

			request.setAttribute("erro", "Não foi possível atualizar os dados.");

			request.getRequestDispatcher(ACESSO).forward(request, response);
		}
	}

	private void excluir(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String cpf = request.getParameter("cpf");

		boolean excluido = usuarioDAO.excluir(cpf);

		if (excluido) {

			HttpSession session = request.getSession(false);

			if (session != null) {

				session.invalidate();
			}

			request.setAttribute("sucesso", "Conta excluída com sucesso.");

			request.getRequestDispatcher(ACESSO).forward(request, response);

		} else {

			request.setAttribute("erro", "Não foi possível excluir a conta.");

			request.getRequestDispatcher(ACESSO).forward(request, response);
		}
	}

	private void sair(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession(false);

		if (session != null) {

			session.invalidate();
		}

		response.sendRedirect(request.getContextPath() + ACESSO);
	}

}