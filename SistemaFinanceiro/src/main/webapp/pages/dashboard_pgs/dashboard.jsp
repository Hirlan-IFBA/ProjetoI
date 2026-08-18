<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList" %>
<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel" %>
<%@ page import="br.com.SaldoPlus.Model.TransferenciaModel" %>
<%@ page import="br.com.SaldoPlus.Model.UsuarioModel" %>

<%
    UsuarioModel usuario =
        (UsuarioModel) session.getAttribute("usuario");

    if (usuario == null) {
        response.sendRedirect(
            request.getContextPath()
            + "/UsuarioController?action=login"
        );
        return;
    }

    
    /*
     * =====================================================
     * DADOS FINANCEIROS
     * =====================================================
     */

    Double saldoAtual =
        (Double) request.getAttribute("saldoAtual");

    Double entradasMes =
        (Double) request.getAttribute("entradasMes");

    Double saidasMes =
        (Double) request.getAttribute("saidasMes");

    Double saldoFuturo =
        (Double) request.getAttribute("saldoFuturo");


    if (saldoAtual == null) {
        saldoAtual = 0.0;
    }

    if (entradasMes == null) {
        entradasMes = 0.0;
    }

    if (saidasMes == null) {
        saidasMes = 0.0;
    }

    if (saldoFuturo == null) {
        saldoFuturo = 0.0;
    }


    /*
     * =====================================================
     * CONTAS
     * =====================================================
     */

    ArrayList<ContaFinanceiraModel> contas =
        (ArrayList<ContaFinanceiraModel>)
        request.getAttribute("contas");

    if (contas == null) {
        contas = new ArrayList<>();
    }
    
    


    /*
     * =====================================================
     * PRÓXIMAS MOVIMENTAÇÕES
     * =====================================================
     */

    ArrayList<TransferenciaModel> movimentacoes =
        (ArrayList<TransferenciaModel>)
        request.getAttribute("proximasMovimentacoes");

    if (movimentacoes == null) {
        movimentacoes = new ArrayList<>();
    }
    
    /*
     * =====================================================
     * DADOS DO GRÁFICO
     * =====================================================
     */

    ArrayList<String> graficoMeses =
        (ArrayList<String>)
        request.getAttribute("graficoMeses");

    ArrayList<Double> graficoValores =
        (ArrayList<Double>)
        request.getAttribute("graficoValores");

    if (graficoMeses == null) {
        graficoMeses = new ArrayList<>();
    }

    if (graficoValores == null) {
        graficoValores = new ArrayList<>();
    }


    /*
     * =====================================================
     * MAIOR VALOR DO GRÁFICO
     * =====================================================
     */

    double maiorValorGrafico = 0.0;

    for (Double valor : graficoValores) {

        if (valor != null &&
            valor > maiorValorGrafico) {

            maiorValorGrafico = valor;
        }
    }


    /*
     * Evita divisão por zero.
     */

    if (maiorValorGrafico <= 0) {
        maiorValorGrafico = 1.0;
    }
%>


<!DOCTYPE html>

<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Saldo+ | Dashboard</title>

    <!-- CSS -->

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/pages/dashboard_pgs/style.css">

</head>


<body>


<div class="app">


    <!-- =====================================================
         MENU LATERAL
         ===================================================== -->

    <aside class="sidebar">


    <!-- LOGO -->

    <div class="logo">

        <h1>
            Saldo<span>+</span>
        </h1>

        <p>
            Controle financeiro
        </p>

    </div>


    <!-- MENU PRINCIPAL -->

    <nav class="menu">

        <a href="${pageContext.request.contextPath}/DashboardController"
           class="active">
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/TransferenciaController?action=listar">
            Movimentações
        </a>

        <a href="${pageContext.request.contextPath}/ContaFinanceiraController?action=listar">
            Contas
        </a>

        <a href="${pageContext.request.contextPath}/CategoriaController?action=listar">
            Categorias
        </a>

        <a href="${pageContext.request.contextPath}/TransferenciaController?action=previsao">
            Previsão
        </a>

    </nav>


    <!-- PARTE INFERIOR DA SIDEBAR -->

    <div class="sidebar-bottom">


        <!-- USUÁRIO -->

        <div class="user-box">

            <div class="user-avatar">

                <%= usuario.getNome()
                    .substring(0, 1)
                    .toUpperCase() %>

            </div>


            <div class="user-info">

                <strong>
                    <%= usuario.getNome() %>
                </strong>

                <span>
                    <%= usuario.getEmail() %>
                </span>

                <small>
                    Logado
                </small>

            </div>

        </div>


        <!-- AÇÕES DA CONTA -->

        <div class="sidebar-actions">

            <a href="${pageContext.request.contextPath}/ConfiguracaoController?action=abrir">
                Configurações
            </a>

            <a href="${pageContext.request.contextPath}/UsuarioController?action=sair">
                Sair
            </a>

        </div>

    </div>


</aside>
    <!-- =====================================================
         CONTEÚDO PRINCIPAL
         ===================================================== -->

    <main class="main-content">


        <!-- =================================================
             TOPO
             ================================================= -->

        <div class="topbar">


            <div>

                <h2>

                    Olá,
                    <%= usuario.getNome() %>!

                </h2>


                <p>

                    Aqui está um resumo das suas finanças.

                </p>

            </div>


            <div class="actions">


              <a href="${pageContext.request.contextPath}/TransferenciaController?action=novo"
   class="btn-primary">
    + Nova Movimentação
</a>
                 

            </div>

        </div>


        <!-- =================================================
             CARDS PRINCIPAIS
             ================================================= -->

        <section class="cards">


            <!-- SALDO ATUAL -->

            <div class="card">

                <p>
                    Saldo atual
                </p>


                <h3>

                    R$

                    <%= String.format(
                        "%.2f",
                        saldoAtual
                    ).replace(".", ",") %>

                </h3>


                <span class="<%= saldoAtual >= 0
                    ? "positive"
                    : "negative" %>">

                    <%= saldoAtual >= 0
                        ? "Saldo positivo"
                        : "Saldo negativo" %>

                </span>

            </div>


            <!-- ENTRADAS -->

            <div class="card">

                <p>
                    Entradas do mês
                </p>


                <h3 class="positive">

                    R$

                    <%= String.format(
                        "%.2f",
                        entradasMes
                    ).replace(".", ",") %>

                </h3>


                <span>

                    Entradas realizadas

                </span>

            </div>


            <!-- SAÍDAS -->

            <div class="card">

                <p>
                    Saídas do mês
                </p>


                <h3 class="negative">

                    R$

                    <%= String.format(
                        "%.2f",
                        saidasMes
                    ).replace(".", ",") %>

                </h3>


                <span>

                    Saídas realizadas

                </span>

            </div>


            <!-- SALDO FUTURO -->

            <div class="card">

                <p>
                    Saldo futuro
                </p>


                <h3 class="<%= saldoFuturo >= 0
                    ? "positive"
                    : "negative" %>">

                    R$

                    <%= String.format(
                        "%.2f",
                        saldoFuturo
                    ).replace(".", ",") %>

                </h3>


                <span>

                    Previsão para os próximos 3 meses

                </span>

            </div>


        </section>


        <!-- =================================================
             MOVIMENTAÇÕES + CONTAS
             ================================================= -->

        <section class="dashboard-grid-resumo">


            <!-- =================================================
                 MOVIMENTAÇÕES
                 ================================================= -->

            <div class="panel">


                <div class="panel-header">

                    <h3>

                        Próximas movimentações

                    </h3>


                    <a href="${pageContext.request.contextPath}/TransferenciaController?action=listar">

                        Ver todas

                    </a>

                </div>


                <div class="table-wrapper">


                    <table>


                        <thead>

                            <tr>

                                <th>
                                    Descrição
                                </th>

                                <th>
                                    Tipo
                                </th>

                                <th>
                                    Valor
                                </th>

                                <th>
                                    Data
                                </th>

                                <th>
                                    Status
                                </th>

                            </tr>

                        </thead>


                        <tbody>


                        <%

                            int limite = 0;


                            for (TransferenciaModel movimentacao
                                    : movimentacoes) {


                                if (limite >= 5) {
                                    break;
                                }


                                limite++;

                        %>


                            <tr>


                                <!-- DESCRIÇÃO -->

                                <td>

                                    <%= movimentacao
                                        .getDescTransferencia() %>

                                </td>


                                <!-- TIPO -->

                                <td>


                                    <%

                                        String tipo =
                                            movimentacao
                                            .getTipoTransferencia();


                                        if ("Entrada"
                                                .equalsIgnoreCase(tipo)) {

                                    %>


                                        <span class="income">

                                            Entrada

                                        </span>


                                    <%

                                        } else {

                                    %>


                                        <span class="expense">

                                            Saída

                                        </span>


                                    <%

                                        }

                                    %>


                                </td>


                                <!-- VALOR -->

                                <td>

                                    R$

                                    <%= String.format(
                                        "%.2f",
                                        movimentacao
                                            .getValorTransferencia()
                                    ).replace(".", ",") %>

                                </td>


                                <!-- DATA -->

                                <td>

                                    <%= movimentacao
                                        .getDataTransferencia() %>

                                </td>


                                <!-- STATUS -->

                                <td>


                                    <%

                                        String status =
                                            movimentacao
                                            .getStatusTransferencia();


                                        if ("Na Conta"
                                                .equalsIgnoreCase(status)) {

                                    %>


                                        <span class="status conta">

                                            Na conta

                                        </span>


                                    <%

                                        } else if
                                            ("Cancelado"
                                                .equalsIgnoreCase(status)) {

                                    %>


                                        <span class="status cancelado">

                                            Cancelado

                                        </span>


                                    <%

                                        } else {

                                    %>


                                        <span class="status previsto">

                                            Previsto

                                        </span>


                                    <%

                                        }

                                    %>


                                </td>


                            </tr>


                        <%

                            }


                            if (movimentacoes.isEmpty()) {

                        %>


                            <tr>

                                <td colspan="5">

                                    Nenhuma movimentação cadastrada.

                                </td>

                            </tr>


                        <%

                            }

                        %>


                        </tbody>


                    </table>


                </div>


            </div>


            <!-- =================================================
                 CONTAS
                 ================================================= -->

            <div class="panel">


                <div class="panel-header">

                    <h3>

                        Minhas contas

                    </h3>


                    <a href="${pageContext.request.contextPath}/contas.jsp">

                        Ver todas

                    </a>

                </div>


                <%

                    if (contas.isEmpty()) {

                %>


                    <div class="account">


                        <div>

                            <strong>

                                Nenhuma conta

                            </strong>


                            <p>

                                Cadastre sua primeira conta.

                            </p>

                        </div>


                    </div>


                <%

                    } else {


                        int limiteContas = 0;


                        for (ContaFinanceiraModel conta
                                : contas) {


                            if (limiteContas >= 4) {
                                break;
                            }


                            limiteContas++;

                %>


                    <div class="account">


                        <div>


                            <strong>

                                <%= conta.getNomeConta() %>

                            </strong>


                            <p>

                                <%= conta.getTipoConta() %>

                            </p>


                        </div>


                        <div class="amount">

                            R$

                            <%= String.format(
                                "%.2f",
                                conta.getSaldoInicial()
                            ).replace(".", ",") %>

                        </div>


                    </div>


                <%

                        }

                    }

                %>


            </div>


        </section>


        <!-- =================================================
     PREVISÃO
     ================================================= -->

<section class="panel">

    <div class="panel-header">

        <h3>
            Previsão de saldo
        </h3>

        <a href="${pageContext.request.contextPath}/TransferenciaController?action=previsao">
            Ver previsão
        </a>

    </div>


    <div class="forecast">

        <%
            for (
                int i = 0;
                i < graficoMeses.size()
                && i < graficoValores.size();
                i++
            ) {

                String mes =
                    graficoMeses.get(i);

                double valor =
                    graficoValores.get(i);


                /*
                 * Calcula altura da barra.
                 */

                double percentual =
                    (Math.max(valor, 0)
                    / maiorValorGrafico) * 100;


                /*
                 * Garante uma altura mínima
                 * para valores positivos pequenos.
                 */

                if (valor > 0 &&
                    percentual < 8) {

                    percentual = 8;
                }


                /*
                 * Classe da barra.
                 */

                String classeBarra = "";

                if (valor < 0) {

                    classeBarra = "red";

                } else if (
                    saldoAtual > 0 &&
                    valor < (saldoAtual * 0.4)
                ) {

                    classeBarra = "orange";
                }
        %>


            <div class="month">

                <span>
                    <%= mes %>
                </span>


                <div
                    class="bar <%= classeBarra %>"
                    style="height: <%= percentual %>%;">

                </div>


                <p>

                    R$
                    <%= String.format(
                            "%.2f",
                            valor
                        ).replace(".", ",") %>

                </p>

            </div>


        <%
            }
        %>


    </div>

</section>


    </main>


</div>


</body>

</html>