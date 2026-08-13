package br.com.SaldoPlus.Controller;

import java.io.IOException;
import java.util.List;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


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
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if (action == null || action.equals("listar")) {

                listarCategorias(request, response);

            } else if (action.equals("editar")) {

                editarFormulario(request, response);

            } else {

                response.sendRedirect("dashboard.jsp");
            }

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            switch (action) {

                case "adicionar":
                    adicionarCategoria(request, response);
                    break;

                case "editar":
                    editarCategoria(request, response);
                    break;

                case "deletar":
                    deletarCategoria(request, response);
                    break;

                default:
                    listarCategorias(request, response);
                    break;
            }

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }

    private void adicionarCategoria(HttpServletRequest request,
                                    HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String tipo = request.getParameter("tipo");
        String descricao = request.getParameter("descricao");

        CategoriaModel categoria = new CategoriaModel();

        categoria.setNomeCategoria(nome);
        categoria.setTipoCategoria(tipo);
        categoria.setDescCategoria(descricao);

        boolean cadastrado = categoriaDAO.cadastrar(categoria);

        if (cadastrado) {

            response.sendRedirect(
                    "CategoriaController?action=listar");

        } else {

            request.setAttribute(
                    "erro",
                    "Não foi possível cadastrar a categoria.");

            request.getRequestDispatcher("/categorias.jsp")
                   .forward(request, response);
        }
    }

    private void editarFormulario(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        CategoriaModel categoria =
                categoriaDAO.buscarID(Integer.parseInt(id));

        if (categoria != null) {

            request.setAttribute("categoria", categoria);

            request.getRequestDispatcher("/editarCategoria.jsp")
                   .forward(request, response);

        } else {

            response.sendRedirect(
                    "CategoriaController?action=listar");
        }
    }

    private void editarCategoria(HttpServletRequest request,
                                 HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        String nome = request.getParameter("nome");
        String tipo = request.getParameter("tipo");
        String descricao = request.getParameter("descricao");

        CategoriaModel categoria = new CategoriaModel();

        categoria.setID_Categoria(id);
        categoria.setNomeCategoria(nome);
        categoria.setTipoCategoria(tipo);
        categoria.setDescCategoria(descricao);

        boolean atualizado =
                categoriaDAO.atualizar(categoria);

        if (atualizado) {

            response.sendRedirect(
                    "CategoriaController?action=listar");

        } else {

            request.setAttribute(
                    "erro",
                    "Não foi possível atualizar a categoria.");

            request.setAttribute("categoria", categoria);

            request.getRequestDispatcher("/editarCategoria.jsp")
                   .forward(request, response);
        }
    }

    private void deletarCategoria(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        boolean excluido =
                categoriaDAO.excluir(id);

        if (excluido) {

            response.sendRedirect(
                    "CategoriaController?action=listar");

        } else {

            request.setAttribute(
                    "erro",
                    "Não foi possível excluir a categoria.");

            listarCategorias(request, response);
        }
    }

    private void listarCategorias(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        List<CategoriaModel> listaCategorias = categoriaDAO.listar();

        request.setAttribute(
                "listaCategorias",
                listaCategorias);

        request.getRequestDispatcher("/categorias.jsp")
               .forward(request, response);
    }
}