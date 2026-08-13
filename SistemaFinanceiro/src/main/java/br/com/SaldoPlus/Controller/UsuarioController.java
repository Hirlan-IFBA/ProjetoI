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

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if (action == null || action.equals("login")) {
                request.getRequestDispatcher("/index.jsp")
                       .forward(request, response);

            } else if (action.equals("sair")) {
                sair(request, response);

            } else {
                response.sendRedirect("index.jsp");
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            switch (action) {

                case "cadastrar":
                    cadastrar(request, response);
                    break;

                case "login":
                    login(request, response);
                    break;

                case "atualizar":
                    atualizar(request, response);
                    break;

                case "excluir":
                    excluir(request, response);
                    break;

                default:
                    response.sendRedirect("index.jsp");
                    break;
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String cpf = request.getParameter("cpf");
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        UsuarioModel usuario = new UsuarioModel();

        usuario.setCPF(cpf);
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(senha);

        boolean cadastrado = usuarioDAO.cadastrar(usuario);

        if (cadastrado) {

            response.sendRedirect("index.jsp");

        } else {

            request.setAttribute("erro", "Não foi possível realizar o cadastro.");

            request.getRequestDispatcher("/cadastro.jsp").forward(request, response);
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        UsuarioModel usuario = usuarioDAO.login(email, senha);

        if (usuario != null) {

            HttpSession session = request.getSession();

            session.setAttribute("usuario", usuario);

            response.sendRedirect("dashboard.jsp");

        } else {

            request.setAttribute("erro","E-mail ou senha inválidos.");

            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    private void atualizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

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

            response.sendRedirect("dashboard.jsp");

        } else {

            request.setAttribute("erro","Não foi possível atualizar os dados.");

            request.getRequestDispatcher("/perfil.jsp").forward(request, response);
        }
    }

    private void excluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String cpf = request.getParameter("cpf");

        boolean excluido = usuarioDAO.excluir(cpf);

        if (excluido) {

            HttpSession session = request.getSession();

            session.invalidate();

            response.sendRedirect("index.jsp");

        } else {

            request.setAttribute("erro","Não foi possível excluir.");

            response.sendRedirect("dashboard.jsp");
        }
    }

    private void sair(HttpServletRequest request, HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
        	session.invalidate();
        }

        response.sendRedirect("index.jsp");
    }
}