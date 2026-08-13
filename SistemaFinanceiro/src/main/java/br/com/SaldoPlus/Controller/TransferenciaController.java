package br.com.SaldoPlus.Controller;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import br.com.SaldoPlus.DAO.TransferenciaDAO;
import br.com.SaldoPlus.Model.TransferenciaModel;

@WebServlet("/TransferenciaController")
public class TransferenciaController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TransferenciaDAO transferenciaDAO;

    @Override
    public void init() throws ServletException {
        transferenciaDAO = new TransferenciaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if (action == null || action.equals("listar")) {

                listar(request, response);

            } else if (action.equals("editar")) {

                carregarEdicao(request, response);

            } else if (action.equals("porConta")) {

                listarPorConta(request, response);

            } else if (action.equals("porPeriodo")) {

                listarPorPeriodo(request, response);

            } else if (action.equals("saldoAtual")) {

                calcularSaldoAtual(request, response);

            } else if (action.equals("saldoFuturo")) {

                calcularSaldoFuturo(request, response);

            } else if (action.equals("totais")) {

                calcularTotais(request, response);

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

            TransferenciaModel transferencia = criarTransferencia(request);

            boolean cadastrada = transferenciaDAO.cadastrar(transferencia);

            if (cadastrada) {

                response.sendRedirect("TransferenciaController?action=listar");

            } else {

                request.setAttribute("erro","Não foi possível cadastrar a movimentação.");

                request.getRequestDispatcher("/nova-movimentacao.jsp").forward(request, response);
            }

        } catch (Exception e) {

            request.setAttribute("erro","Dados inválidos.");

            request.getRequestDispatcher("/nova-movimentacao.jsp").forward(request, response);
        }
    }

    private void carregarEdicao(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        TransferenciaModel transferencia = transferenciaDAO.buscarPorID(id);

        if (transferencia != null) {

            request.setAttribute("transferencia", transferencia);

            request.getRequestDispatcher("/editar-movimentacao.jsp").forward(request, response);

        } else {

            response.sendRedirect("TransferenciaController?action=listar");
        }
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            TransferenciaModel transferencia = criarTransferencia(request);

            transferencia.setID_Transferencia(id);

            boolean atualizado = transferenciaDAO.atualizar(transferencia);

            if (atualizado) {

                response.sendRedirect("TransferenciaController?action=listar");

            } else {

                request.setAttribute("erro", "Não foi possível atualizar a movimentação.");

                request.setAttribute("transferencia", transferencia);

                request.getRequestDispatcher("/editar-movimentacao.jsp").forward(request, response);
            }

        } catch (Exception e) {

            request.setAttribute("erro","Dados inválidos para a movimentação.");

            request.getRequestDispatcher("/editar-movimentacao.jsp").forward(request, response);
        }
    }

    private void deletar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        boolean excluida = transferenciaDAO.excluir(id);

        if (excluida) {

            response.sendRedirect("TransferenciaController?action=listar");

        } else {

            request.setAttribute("erro", "A movimentação não foi excluida.");

            listar(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<TransferenciaModel> lista = transferenciaDAO.listar();

        request.setAttribute("listaTransferencias", lista);

        request.getRequestDispatcher("/movimentacoes.jsp").forward(request, response);
    }

    private void listarPorConta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idConta = Integer.parseInt(request.getParameter("idConta"));

        ArrayList<TransferenciaModel> lista = transferenciaDAO.listarPorConta(idConta);

        request.setAttribute("listaTransferencias", lista);

        request.getRequestDispatcher("/movimentacoes.jsp").forward(request, response);
    }

    private void listarPorPeriodo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idConta = Integer.parseInt(request.getParameter("idConta"));

        Date dataInicio = Date.valueOf(request.getParameter("dataInicio"));

        Date dataFim = Date.valueOf(request.getParameter("dataFim"));

        ArrayList<TransferenciaModel> lista = transferenciaDAO.listarPorPeriodo(
              idConta,
              dataInicio,
              dataFim);

        request.setAttribute("listaTransferencias",lista);

        request.getRequestDispatcher("/movimentacoes.jsp").forward(request, response);
    }

    private void calcularSaldoAtual(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idConta = Integer.parseInt(request.getParameter("idConta"));

        double saldo = transferenciaDAO.calcularSaldoAtual(idConta);

        request.setAttribute("saldoAtual", saldo);

        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }

    private void calcularSaldoFuturo(HttpServletRequest request, HttpServletResponse response)
    		throws ServletException, IOException {

        int idConta = Integer.parseInt(request.getParameter("idConta"));

        Date dataFinal = Date.valueOf(request.getParameter("dataFinal"));

        double saldo = transferenciaDAO.calcularSaldoFuturo(idConta, dataFinal);

        request.setAttribute("saldoFuturo", saldo);

        request.getRequestDispatcher("/previsao.jsp").forward(request, response);
    }

    private void calcularTotais(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idConta = Integer.parseInt(request.getParameter("idConta"));

        double entradas = transferenciaDAO.totalEntradas(idConta);

        double saidas = transferenciaDAO.totalSaidas(idConta);

        request.setAttribute("totalEntradas", entradas);

        request.setAttribute("totalSaidas", saidas);

        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }

    private TransferenciaModel criarTransferencia(HttpServletRequest request) {

        TransferenciaModel transferencia = new TransferenciaModel();

        int contaFinanceiraID = Integer.parseInt(request.getParameter("contaFinanceiraID"));

        int categoriaID = Integer.parseInt(request.getParameter("categoriaID"));

        String recorrenciaParametro = request.getParameter("recorrenciaID");

        String tipoTransferencia = request.getParameter("tipoTransferencia");

        String statusTransferencia = request.getParameter("statusTransferencia");

        double valorTransferencia = Double.parseDouble( request.getParameter("valorTransferencia"));

        Date dataTransferencia = Date.valueOf(request.getParameter("dataTransferencia"));

        boolean recorrente =
                Boolean.parseBoolean(request.getParameter("recorrente"));

        String descTransferencia = request.getParameter("descTransferencia");

        transferencia.setContaFinanceiraID(contaFinanceiraID);

        transferencia.setCategoriaID(categoriaID);

        ///////////////////////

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
}