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

@WebServlet("/ConfiguracaoController")
public class ConfiguracaoController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private UsuarioDAO usuarioDAO;

	@Override
	public void init() throws ServletException {

		usuarioDAO = new UsuarioDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("usuario") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/usuario_pgs/acesso.jsp");

			return;
		}

		String action = request.getParameter("action");

		if (action == null || action.equals("abrir")) {

			abrirConfiguracoes(request, response);

		} else {

			response.sendRedirect(request.getContextPath() + "/ConfiguracaoController?action=abrir");
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("usuario") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/usuario_pgs/acesso.jsp");

			return;
		}

		String action = request.getParameter("action");

		try {

			if ("atualizarPerfil".equals(action)) {

				atualizarPerfil(request, response);

			} else if ("alterarSenha".equals(action)) {

				alterarSenha(request, response);
			} else {

				response.sendRedirect(request.getContextPath() + "/ConfiguracaoController?action=abrir");
			}

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro", "Não foi possível realizar a operação.");

			abrirConfiguracoes(request, response);
		}
	}

	private void abrirConfiguracoes(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

		request.setAttribute("usuario", usuario);

		request.getRequestDispatcher("/pages/configuracao_pgs/configuracoes.jsp").forward(request, response);
	}

	private void atualizarPerfil(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

		String nome = request.getParameter("nome");

		String email = request.getParameter("email");

		if (nome == null || nome.trim().isEmpty()) {

			request.setAttribute("erro", "Informe o nome.");

			abrirConfiguracoes(request, response);

			return;
		}

		if (email == null || email.trim().isEmpty()) {

			request.setAttribute("erro", "Informe o e-mail.");

			abrirConfiguracoes(request, response);

			return;
		}

		usuario.setNome(nome.trim());

		usuario.setEmail(email.trim());

		boolean atualizado = usuarioDAO.atualizar(usuario);

		if (atualizado) {

			session.setAttribute("usuario", usuario);

			request.setAttribute("sucesso", "Perfil atualizado com sucesso.");

		} else {

			request.setAttribute("erro", "Não foi possível atualizar o perfil.");
		}

		abrirConfiguracoes(request, response);
	}

	private void alterarSenha(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

		String senhaAtual = request.getParameter("senhaAtual");

		String novaSenha = request.getParameter("novaSenha");

		String confirmarSenha = request.getParameter("confirmarSenha");

		if (senhaAtual == null || senhaAtual.trim().isEmpty()) {

			request.setAttribute("erro", "Informe sua senha atual.");

			abrirConfiguracoes(request, response);

			return;
		}

		if (novaSenha == null || novaSenha.trim().isEmpty()) {

			request.setAttribute("erro", "Informe a nova senha.");

			abrirConfiguracoes(request, response);

			return;
		}

		if (confirmarSenha == null || confirmarSenha.trim().isEmpty()) {

			request.setAttribute("erro", "Confirme a nova senha.");

			abrirConfiguracoes(request, response);

			return;
		}

		if (!novaSenha.equals(confirmarSenha)) {

			request.setAttribute("erro", "A nova senha e a confirmação não são iguais.");

			abrirConfiguracoes(request, response);

			return;
		}

		if (senhaAtual.equals(novaSenha)) {

			request.setAttribute("erro", "A nova senha deve ser diferente da senha atual.");

			abrirConfiguracoes(request, response);

			return;
		}

		boolean alterada = usuarioDAO.alterarSenha(usuario.getCPF(), senhaAtual, novaSenha);

		if (alterada) {

			request.setAttribute("sucesso", "Senha alterada com sucesso.");

		} else {

			request.setAttribute("erro", "A senha atual está incorreta.");
		}

		abrirConfiguracoes(request, response);
	}
}