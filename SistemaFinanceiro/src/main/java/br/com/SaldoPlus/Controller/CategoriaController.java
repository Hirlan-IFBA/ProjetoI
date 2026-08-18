package br.com.SaldoPlus.Controller;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import br.com.SaldoPlus.Model.UsuarioModel;

import br.com.SaldoPlus.DAO.CategoriaDAO;
import br.com.SaldoPlus.Model.CategoriaModel;

@WebServlet("/CategoriaController")
public class CategoriaController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private CategoriaDAO categoriaDAO;

	@Override
	public void init() throws ServletException {
		categoriaDAO = new CategoriaDAO();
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

			} else if (action.equals("porUsuario")) {

				listarPorUsuario(request, response);

			} else if (action.equals("porTipo")) {

				listarPorTipo(request, response);

			} else {

				response.sendRedirect("/pages/dashboard_pgs/dashboard.jsp");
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

			HttpSession session = request.getSession(false);

			if (session == null) {
				throw new ServletException("Sessão não encontrada.");
			}

			UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

			if (usuario == null) {
				throw new ServletException("Usuário não autenticado.");
			}

			CategoriaModel categoria = criarCategoria(request);

			categoria.setUsuarioCPF(usuario.getCPF());

			boolean cadastrada = categoriaDAO.cadastrar(categoria);

			if (cadastrada) {

				response.sendRedirect(request.getContextPath() + "/CategoriaController?action=listar");

			} else {

				request.setAttribute("erro", "Não foi possível cadastrar a categoria.");

				listar(request, response);
			}

		} catch (Exception e) {

			e.printStackTrace();

			request.setAttribute("erro", "Erro ao cadastrar categoria: " + e.getMessage());

			listar(request, response);
		}
	}

	private void carregarEdicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		CategoriaModel categoria = categoriaDAO.buscarID(id);

		if (categoria != null) {

			request.setAttribute("categoria", categoria);

			request.getRequestDispatcher("/pages/categoria_pgs/editarcategorias.jsp").forward(request, response);

		} else {

			response.sendRedirect("CategoriaController?action=listar");
		}
	}

	private void editar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {

			int id = Integer.parseInt(request.getParameter("id"));

			CategoriaModel categoria = criarCategoria(request);

			categoria.setID_Categoria(id);

			boolean atualizado = categoriaDAO.atualizar(categoria);

			if (atualizado) {

				response.sendRedirect("CategoriaController?action=listar");

			} else {

				request.setAttribute("erro", "Não foi possível atualizar a categoria.");

				request.setAttribute("categoria", categoria);

				request.getRequestDispatcher("/pages/categoria_pgs/editarcategorias.jsp").forward(request, response);
			}

		} catch (Exception e) {

			request.setAttribute("erro", "Dados inválidos para a categoria.");

			request.getRequestDispatcher("/pages/categoria_pgs/editarcategorias.jsp").forward(request, response);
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

			CategoriaModel categoria = categoriaDAO.buscarID(id);

			if (categoria == null) {

				request.getSession().setAttribute("erroCategoria", "A categoria não foi encontrada.");

				listar(request, response);

				return;
			}

			if (!usuario.getCPF().equals(categoria.getUsuarioCPF())) {

				request.getSession().setAttribute("erroCategoria",
						"A categoria selecionada não pertence " + "ao usuário logado.");

				listar(request, response);

				return;
			}

			if (categoriaDAO.possuiMovimentacoes(id)) {

				request.getSession().setAttribute("erroCategoria", "Não é possível excluir esta categoria "
						+ "porque existem movimentações vinculadas " + "a ela.");

				listar(request, response);

				return;
			}

			boolean excluida = categoriaDAO.excluir(id);

			if (excluida) {

				request.getSession().setAttribute("sucessoCategoria", "Categoria excluída com sucesso.");

			} else {

				request.getSession().setAttribute("erroCategoria", "Não foi possível excluir a categoria.");
			}

			listar(request, response);

		} catch (NumberFormatException e) {

			request.getSession().setAttribute("erroCategoria", "ID da categoria inválido.");

			listar(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			request.getSession().setAttribute("erroCategoria", "Ocorreu um erro ao excluir a categoria.");

			listar(request, response);
		}
	}

	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {
			throw new ServletException("Sessão não encontrada.");
		}

		UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

		if (usuario == null) {
			throw new ServletException("Usuário não autenticado.");
		}

		String cpf = usuario.getCPF();

		ArrayList<CategoriaModel> lista = categoriaDAO.listarPorUsuario(cpf);

		request.setAttribute("listaCategorias", lista);

		request.getRequestDispatcher("/pages/categoria_pgs/categorias.jsp").forward(request, response);
	}

	private void listarPorUsuario(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String cpf = request.getParameter("cpf");

		ArrayList<CategoriaModel> lista = categoriaDAO.listarPorUsuario(cpf);

		request.setAttribute("listaCategorias", lista);

		request.getRequestDispatcher("/pages/categoria_pgs/categorias.jsp").forward(request, response);
	}

	private void listarPorTipo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String cpf = request.getParameter("cpf");
		String tipo = request.getParameter("tipo");

		ArrayList<CategoriaModel> lista = categoriaDAO.listarPorTipo(cpf, tipo);

		request.setAttribute("listaCategorias", lista);

		request.getRequestDispatcher("/pages/categoria_pgs/categorias.jsp").forward(request, response);
	}

	private CategoriaModel criarCategoria(HttpServletRequest request) {

		CategoriaModel categoria = new CategoriaModel();

		String nome = request.getParameter("nomeCategoria");

		String tipo = request.getParameter("tipoCategoria");

		String descricao = request.getParameter("descCategoria");

		categoria.setNomeCategoria(nome);
		categoria.setTipoCategoria(tipo);
		categoria.setDescCategoria(descricao);

		return categoria;
	}

	private UsuarioModel obterUsuario(HttpServletRequest request) {

		HttpSession session = request.getSession(false);

		if (session == null) {
			return null;
		}

		return (UsuarioModel) session.getAttribute("usuario");
	}
}