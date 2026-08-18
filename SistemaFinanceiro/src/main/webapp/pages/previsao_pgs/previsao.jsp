<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.Date" %>
<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel" %>
<%@ page import="br.com.SaldoPlus.Model.TransferenciaModel" %>
<%@ page import="br.com.SaldoPlus.Model.UsuarioModel" %>

<%
    /*
     * =========================================================
     * CONTAS
     * =========================================================
     */

    ArrayList<ContaFinanceiraModel> contas =
        (ArrayList<ContaFinanceiraModel>)
        request.getAttribute("listaContas");

    if (contas == null) {
        contas = new ArrayList<>();
    }


    /*
     * =========================================================
     * SALDOS
     * =========================================================
     */

    Double saldoAtual =
        (Double) request.getAttribute("saldoAtual");

    Double saldoFuturo =
        (Double) request.getAttribute("saldoFuturo");
    
    Double saldoProximoMes =
    	    (Double) request.getAttribute("saldoProximoMes");

    	Double saldoMesSeguinte =
    	    (Double) request.getAttribute("saldoMesSeguinte");

    	if (saldoProximoMes == null) {
    	    saldoProximoMes = 0.0;
    	}

    	if (saldoMesSeguinte == null) {
    	    saldoMesSeguinte = 0.0;
    	}

    if (saldoAtual == null) {
        saldoAtual = 0.0;
    }

    if (saldoFuturo == null) {
        saldoFuturo = 0.0;
    }
    
    Double entradasPrevistas =
    	    (Double) request.getAttribute("entradasPrevistas");

    	Double saidasPrevistas =
    	    (Double) request.getAttribute("saidasPrevistas");

    	if (entradasPrevistas == null) {
    	    entradasPrevistas = 0.0;
    	}

    	if (saidasPrevistas == null) {
    	    saidasPrevistas = 0.0;
    	}
    	
    	String saldoProximoMesFormatado =
    		    String.format(
    		        "%.2f",
    		        saldoProximoMes
    		    ).replace(".", ",");

    		String saldoMesSeguinteFormatado =
    		    String.format(
    		        "%.2f",
    		        saldoMesSeguinte
    		    ).replace(".", ",");
    		
    	String entradasPrevistasFormatado =
    		    String.format("%.2f", entradasPrevistas)
    		    .replace(".", ",");

    		String saidasPrevistasFormatado =
    		    String.format("%.2f", saidasPrevistas)
    		    .replace(".", ",");


    /*
     * =========================================================
     * CONTA SELECIONADA
     * =========================================================
     */

    Integer idContaSelecionada =
        (Integer) request.getAttribute("idContaSelecionada");

    if (idContaSelecionada == null) {
        idContaSelecionada = 0;
    }


    /*
     * =========================================================
     * DATA SELECIONADA
     * =========================================================
     */

    Date dataSelecionada =
        (Date) request.getAttribute("dataSelecionada");


    /*
     * =========================================================
     * USUÁRIO
     * =========================================================
     */

    String nomeUsuario = "Usuário";
    String emailUsuario = "";

    UsuarioModel usuario =
        (UsuarioModel) session.getAttribute("usuario");

    if (usuario != null) {

        if (usuario.getNome() != null &&
            !usuario.getNome().isEmpty()) {

            nomeUsuario = usuario.getNome();
        }

        if (usuario.getEmail() != null) {

            emailUsuario = usuario.getEmail();
        }
    }

    String inicial =
        nomeUsuario.substring(0, 1).toUpperCase();


    /*
     * =========================================================
     * FORMATAÇÃO DO SALDO
     * =========================================================
     */

    String saldoAtualFormatado =
        String.format("%.2f", saldoAtual)
        .replace(".", ",");

    String saldoFuturoFormatado =
        String.format("%.2f", saldoFuturo)
        .replace(".", ",");


    /*
     * =========================================================
     * CLASSE DO SALDO FUTURO
     * =========================================================
     */

    String classeSaldoFuturo = "positive";

    if (saldoFuturo < 0) {
        classeSaldoFuturo = "negative";
    }
%>


<!DOCTYPE html>

<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>
        Saldo+ | Previsão de Saldo Futuro
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/pages/dashboard_pgs/style.css">

</head>


<body>

<div class="app">


    <!-- =====================================================
         MENU LATERAL
         ===================================================== -->

   <aside class="sidebar">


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

        <a href="${pageContext.request.contextPath}/DashboardController">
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

        <a href="${pageContext.request.contextPath}/TransferenciaController?action=previsao"
           class="active">
            Previsão
        </a>

    </nav>


    <!-- PARTE INFERIOR DA SIDEBAR -->

    <div class="sidebar-bottom">


        <!-- USUÁRIO -->

        <div class="user-box">

            <div class="user-avatar">

                <%= inicial %>

            </div>


            <div class="user-info">

                <strong>
                    <%= nomeUsuario %>
                </strong>

                <% if (!emailUsuario.isEmpty()) { %>

                    <span>
                        <%= emailUsuario %>
                    </span>

                <% } %>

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


        <!-- TOPO -->

        <header class="topbar">

            <div>

                <h2>
                    Previsão de Saldo Futuro
                </h2>

                <p>
                    Projete seu saldo futuro.
                </p>

            </div>


            <div class="actions">

                <a href="${pageContext.request.contextPath}/TransferenciaController?action=novo"
                   class="btn-primary">

                    + Nova Movimentação

                </a>

            </div>

        </header>


        <!-- =================================================
             MENSAGEM DE ERRO
             ================================================= -->

        <% if (request.getAttribute("erro") != null) { %>

            <section class="panel">

                <div class="panel-header">

                    <h3>
                        Erro
                    </h3>

                </div>

                <p>
                    <%= request.getAttribute("erro") %>
                </p>

            </section>

        <% } %>


        <!-- =================================================
             CONSULTAR PREVISÃO
             ================================================= -->

        <section class="panel">

            <div class="panel-header">

                <h3>
                    Consultar Previsão
                </h3>

            </div>


            <form action="${pageContext.request.contextPath}/TransferenciaController"
                  method="get">


                <input type="hidden"
                       name="action"
                       value="saldoFuturo">


                <div class="form-grid">


                    <!-- CONTA -->

                    <div class="input-group">

    <label for="idConta">
        Conta financeira
    </label>

    <select
        id="idConta"
        name="idConta">

        <option value="">
            Todas as contas
        </option>

        <%
            for (ContaFinanceiraModel conta : contas) {
        %>

            <option
                value="<%= conta.getID_ContaFinanceira() %>"
                <%= idContaSelecionada ==
                     conta.getID_ContaFinanceira()
                     ? "selected"
                     : "" %>>

                <%= conta.getNomeConta() %>

            </option>

        <%
            }
        %>

    </select>

</div>


                    <!-- DATA -->

                    <div class="input-group">

                        <label for="previsao-data">
                            Data futura
                        </label>


                        <input type="date"
                               id="previsao-data"
                               name="dataFinal"
                               value="<%= dataSelecionada != null
                                    ? dataSelecionada.toString()
                                    : "" %>"
                               required>

                    </div>


                </div>


                <div class="form-actions">

                    <button class="btn-primary"
                            type="submit">

                        Calcular Previsão

                    </button>

                </div>


            </form>

        </section>


        <!-- =================================================
             CARDS
             ================================================= -->

        <section class="cards">


            <!-- SALDO ATUAL -->

            <div class="card">

                <p>
                    Saldo Atual
                </p>

                <h3>
                    R$ <%= saldoAtualFormatado %>
                </h3>

                <span class="positive">
                    Valor confirmado
                </span>

            </div>


            <!-- ENTRADAS -->

            <!-- ENTRADAS -->

<div class="card">

    <p>
        Entradas Previstas
    </p>

    <h3>
        R$ <%= entradasPrevistasFormatado %>
    </h3>

    <span class="positive">
        Até a data escolhida
    </span>

</div>


<!-- SAÍDAS -->

<div class="card">

    <p>
        Saídas Previstas
    </p>

    <h3>
        R$ <%= saidasPrevistasFormatado %>
    </h3>

    <span class="negative">
        Até a data escolhida
    </span>

</div>


            <!-- SALDO FUTURO -->

            <div class="card alert-card">

                <p>
                    Saldo Futuro
                </p>

                <h3>
                    R$ <%= saldoFuturoFormatado %>
                </h3>

                <span class="<%= classeSaldoFuturo %>">

                    Resultado previsto

                </span>

            </div>


        </section>


        <!-- =================================================
             LINHA DO TEMPO
             ================================================= -->

        <section class="panel">

            <div class="panel-header">

                <h3>
                    Linha do Tempo da Previsão
                </h3>

            </div>


            <div class="timeline">


                <!-- HOJE -->

                <div class="timeline-item">

                    <strong>
                        Hoje
                    </strong>

                    <p>
                        Saldo atual
                    </p>

                    <h4>
                        R$ <%= saldoAtualFormatado %>
                    </h4>

                </div>


                <!-- PRÓXIMO MÊS -->

                <div class="timeline-item">

                    <strong>
                        Próximo mês
                    </strong>

                    <p>
                        Considerando lançamentos previstos
                    </p>

                    <h4>
    R$ <%= saldoProximoMesFormatado %>
</h4>

                </div>


                <!-- MÊS SEGUINTE -->

                <div class="timeline-item">

                    <strong>
                        Mês seguinte
                    </strong>

                    <p>
                        Considerando lançamentos previstos
                    </p>

                    <h4>
    R$ <%= saldoMesSeguinteFormatado %>
</h4>

                </div>


                <!-- DATA ALVO -->

                <div class="timeline-item">

                    <strong>
                        Data alvo
                    </strong>

                    <p>
                        Saldo ao final da projeção
                    </p>

                    <h4>
                        R$ <%= saldoFuturoFormatado %>
                    </h4>

                </div>


            </div>

        </section>
        <!-- =====================================================
     MOVIMENTAÇÕES CONSIDERADAS
     ===================================================== -->

<section class="panel">

    <div class="panel-header">

        <h3>
            Movimentações Consideradas
        </h3>

        <span>
            Lançamentos utilizados no cálculo
        </span>

    </div>


    <%
        ArrayList<TransferenciaModel> movimentacoesPrevisao =
            (ArrayList<TransferenciaModel>)
            request.getAttribute(
                "movimentacoesPrevisao"
            );

        if (movimentacoesPrevisao == null) {

            movimentacoesPrevisao =
                new ArrayList<>();
        }
    %>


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
    Conta
</th>

<th>
    Data
</th>

<th>
    Status
</th>

<th>
    Valor
</th>

                </tr>

            </thead>


            <tbody>

            <%
                if (movimentacoesPrevisao.isEmpty()) {
            %>

                <tr>

                    <td
                        colspan="6"
                        style="text-align:center;
                               color:var(--muted);
                               padding:20px;">

                        Nenhuma movimentação prevista
                        até a data selecionada.

                    </td>

                </tr>

            <%
} else {

    for (
        TransferenciaModel transferencia
        : movimentacoesPrevisao
    ) {

        String tipo =
            transferencia.getTipoTransferencia();

        boolean entrada =
            "Entrada".equalsIgnoreCase(tipo);

        String classeValor =
            entrada
                ? "income"
                : "expense";

        String sinal =
            entrada
                ? "+"
                : "-";


        /*
         * Procura o nome da conta.
         */

        String nomeConta = "-";

        for (ContaFinanceiraModel conta : contas) {

            if (conta.getID_ContaFinanceira()
                    == transferencia.getContaFinanceiraID()) {

                nomeConta =
                    conta.getNomeConta();

                break;
            }
        }
%>


                <tr>


                    <!-- DESCRIÇÃO -->

                    <td>

                        <strong>

                            <%= transferencia
                                .getDescTransferencia() != null
                                &&
                                !transferencia
                                    .getDescTransferencia()
                                    .isEmpty()
                                ?
                                transferencia
                                    .getDescTransferencia()
                                :
                                "Sem descrição"
                            %>

                        </strong>

                    </td>


                    <!-- TIPO -->

                    <!-- TIPO -->

<td>

    <%= entrada
        ? "Entrada"
        : "Saída" %>

</td>


<!-- CONTA -->

<td>

    <%= nomeConta %>

</td>


<!-- DATA -->

<td>

    <%= transferencia
        .getDataTransferencia() %>

</td>


                    <!-- STATUS -->

                    <td>

                        <span class="status previsto">

                            Previsto

                        </span>

                    </td>


                    <!-- VALOR -->

                    <td class="<%= classeValor %>">

                        <%= sinal %>
                        R$

                        <%= String.format(
                                "%.2f",
                                transferencia
                                    .getValorTransferencia()
                            ).replace(
                                ".",
                                ","
                            )
                        %>

                    </td>


                </tr>


            <%
                    }
                }
            %>

            </tbody>

        </table>

    </div>

</section>


        <!-- =================================================
             INFORMAÇÕES DA CONSULTA
             ================================================= -->

        <% if (dataSelecionada != null) { %>

    <section class="panel">

        <div class="panel-header">

            <h3>
                Consulta realizada
            </h3>

        </div>

        <p>

            Previsão calculada

            <%
                if (idContaSelecionada > 0) {
            %>

                para a conta selecionada

            <%
                } else {
            %>

                para todas as contas

            <%
                }
            %>

            até
            <strong>
                <%= dataSelecionada %>
            </strong>.

        </p>

    </section>

<% } %>


    </main>

</div>


<script>

document.addEventListener("DOMContentLoaded", function () {

    const campoData =
        document.getElementById("dataFinal");

    if (!campoData.value) {

        const hoje = new Date();

        const data =
            new Date(
                hoje.getFullYear(),
                hoje.getMonth() + 4,
                0
            );

        const ano =
            data.getFullYear();

        const mes =
            String(
                data.getMonth() + 1
            ).padStart(2, "0");

        const dia =
            String(
                data.getDate()
            ).padStart(2, "0");

        campoData.value =
            ano + "-" + mes + "-" + dia;
    }

});

</script>

</body>

</html>