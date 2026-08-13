package br.com.SaldoPlus.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import br.com.SaldoPlus.DAO.ContaFinanceiraDAO;
import br.com.SaldoPlus.Model.ContaFinanceiraModel;

@WebServlet("/ContaFinanceiraController")
public class ContaFinanceiraController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ContaFinanceiraDAO contaFinanceiraDAO;

    @Override
    public void init() throws ServletException {
        contaFinanceiraDAO = new ContaFinanceiraDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if (action == null || action.equals("listar")) {

                listarContas(request, response);

            } else if (action.equals("editar")) {

                carregarEdicao(request, response);

            } else {

                response.sendRedirect("dashboard.jsp");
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

                case "adicionar":
                    adicionarConta(request, response);
                    break;

                case "editar":
                    editarConta(request, response);
                    break;

                case "deletar":
                    deletarConta(request, response);
                    break;

                default:
                    listarContas(request, response);
                    break;
            }

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }

    private void adicionarConta(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String tipo = request.getParameter("tipo");
        String saldoInicial = request.getParameter("saldoInicial");

        ContaFinanceiraModel conta = new ContaFinanceiraModel();

        conta.setNomeConta(nome);
        conta.setTipoConta(tipo);
        conta.setSaldoInicial(Double.parseDouble(saldoInicial));

        boolean cadastrada = contaFinanceiraDAO.cadastrar(conta);

        if (cadastrada) {

            response.sendRedirect("ContaFinanceiraController?action=listar");

        } else {

            request.setAttribute("erro", "Não foi possível cadastrar a conta.");

            request.getRequestDispatcher("/contas.jsp").forward(request, response);
        }
    }

    private void carregarEdicao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        ContaFinanceiraModel conta = contaFinanceiraDAO.buscarPorID(id);

        if (conta != null) {

            request.setAttribute("conta", conta);

            request.getRequestDispatcher("/editarConta.jsp").forward(request, response);

        } else {

            response.sendRedirect("ContaFinanceiraController?action=listar");
        }
    }

    private void editarConta(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String nome = request.getParameter("nome");
        String tipo = request.getParameter("tipo");
        String saldoInicial = request.getParameter("saldoInicial");

        ContaFinanceiraModel conta = new ContaFinanceiraModel();

        conta.setID_ContaFinanceira(id);
        conta.setNomeConta(nome);
        conta.setTipoConta(tipo);
        conta.setSaldoInicial(Double.parseDouble(saldoInicial));

        boolean atualizado =
                contaFinanceiraDAO.atualizar(conta);

        if (atualizado) {

            response.sendRedirect("ContaFinanceiraController?action=listar");

        } else {

            request.setAttribute("erro","Não foi possível atualizar.");

            request.setAttribute("conta", conta);

            request.getRequestDispatcher("/editarConta.jsp").forward(request, response);
        }
    }

    private void deletarConta(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        boolean excluida = contaFinanceiraDAO.excluir(id);

        if (excluida) {

            response.sendRedirect("ContaFinanceiraController?action=listar");

        } else {

            request.setAttribute("erro", "Não foi possível excluir a conta.");

            listarContas(request, response);
        }
    }

    private void listarContas(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
    	
    	HttpSession session = request.getSession(false);

    	String cpf = (String) session.getAttribute("CPF");
    	
        List<ContaFinanceiraModel> listaContas = contaFinanceiraDAO.listar(cpf);

        request.setAttribute("listaContas", listaContas);

        request.getRequestDispatcher("/contas.jsp").forward(request, response);

    }
}