<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel" %>
<%@ page import="br.com.SaldoPlus.Model.UsuarioModel" %>

<%
    ContaFinanceiraModel conta =
        (ContaFinanceiraModel) request.getAttribute("conta");

    UsuarioModel usuario =
        (UsuarioModel) session.getAttribute("usuario");

    String erro =
        (String) request.getAttribute("erro");

    if (conta == null) {
        response.sendRedirect(
            request.getContextPath()
            + "/ContaFinanceiraController?action=listar"
        );
        return;
    }

    String iniciais = "U";

    if (usuario != null &&
        usuario.getNome() != null &&
        !usuario.getNome().isEmpty()) {

        iniciais =
            usuario.getNome()
                   .substring(0, 1)
                   .toUpperCase();
    }
%>

<!DOCTYPE html>

<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>
        Saldo+ | Editar Conta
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

        <a href="${pageContext.request.contextPath}/ContaFinanceiraController?action=listar"
           class="active">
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

                <%= iniciais %>

            </div>

            <div class="user-info">

                <strong>
                    <%= usuario != null
                        ? usuario.getNome()
                        : "Usuário" %>
                </strong>

                <span>
                    <%= usuario != null
                        ? usuario.getEmail()
                        : "" %>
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


        <!-- TOPO -->

        <header class="topbar">

            <div>

                <h2>
                    Editar Conta Financeira
                </h2>

                <p>
                    Altere os dados da conta selecionada.
                </p>

            </div>


            <div class="actions">

                <a href="${pageContext.request.contextPath}/ContaFinanceiraController?action=listar"
                   class="btn-secondary">

                    Voltar

                </a>

            </div>

        </header>


        <!-- ERRO -->

        <% if (erro != null) { %>

            <div class="scenario-box"
                 style="background:#fee2e2;
                        border-color:#fecaca;
                        border-left-color:#dc2626;">

                <h4 style="color:#991b1b;">
                    Erro
                </h4>

                <p>
                    <%= erro %>
                </p>

            </div>

        <% } %>


        <!-- =================================================
             FORMULÁRIO
             ================================================= -->

        <section class="panel">

            <div class="panel-header">

                <h3>
                    Dados da conta
                </h3>

            </div>


            <form
                action="${pageContext.request.contextPath}/ContaFinanceiraController"
                method="post">

                <input
                    type="hidden"
                    name="action"
                    value="editar">


                <input
                    type="hidden"
                    name="id"
                    value="<%= conta.getID_ContaFinanceira() %>">


                <div class="form-grid">


                    <!-- NOME -->

                    <div class="input-group">

                        <label for="nomeConta">
                            Nome da conta
                        </label>

                        <input
                            type="text"
                            id="nomeConta"
                            name="nomeConta"
                            value="<%= conta.getNomeConta() != null
                                    ? conta.getNomeConta()
                                    : "" %>"
                            required>

                    </div>


                    <!-- TIPO -->

                    <div class="input-group">

                        <label for="tipoConta">
                            Tipo da conta
                        </label>

                        <select
                            id="tipoConta"
                            name="tipoConta"
                            required>

                            <option
                                value="Conta Digital"
                                <%= "Conta Digital".equalsIgnoreCase(
                                        conta.getTipoConta())
                                        ? "selected"
                                        : "" %>>

                                Conta Digital

                            </option>

                            <option
                                value="Conta Corrente"
                                <%= "Conta Corrente".equalsIgnoreCase(
                                        conta.getTipoConta())
                                        ? "selected"
                                        : "" %>>

                                Conta Corrente

                            </option>

                            <option
                                value="Poupança"
                                <%= "Poupança".equalsIgnoreCase(
                                        conta.getTipoConta())
                                        ? "selected"
                                        : "" %>>

                                Poupança

                            </option>

                            <option
                                value="Carteira Física"
                                <%= "Carteira Física".equalsIgnoreCase(
                                        conta.getTipoConta())
                                        ? "selected"
                                        : "" %>>

                                Carteira Física

                            </option>

                        </select>

                    </div>


                    <!-- SALDO -->

                    <div class="input-group">

                        <label for="saldoInicial">
                            Saldo
                        </label>

                        <input
    type="number"
    id="saldoInicial"
    name="saldoInicial"
    step="0.01"
    value="<%= String.format(
            "%.2f",
            conta.getSaldoInicial()
        ) %>"
    placeholder="Deixe vazio para manter o saldo atual">

                    </div>


                    <!-- BANCO -->

                    <div class="input-group">

                        <label for="banco">
                            Banco
                        </label>

                        <input
                            type="text"
                            id="banco"
                            name="banco"
                            value="<%= conta.getBanco() != null
                                    ? conta.getBanco()
                                    : "" %>"
                            placeholder="Ex: Nubank">

                        <small>
                            Opcional.
                        </small>

                    </div>


                    <!-- STATUS -->

                    <div class="input-group">

                        <label for="ativa">
                            Status da conta
                        </label>

                        <select
                            id="ativa"
                            name="ativa"
                            required>

                            <option
                                value="true"
                                <%= conta.isAtiva()
                                        ? "selected"
                                        : "" %>>

                                Ativa

                            </option>

                            <option
                                value="false"
                                <%= !conta.isAtiva()
                                        ? "selected"
                                        : "" %>>

                                Inativa

                            </option>

                        </select>

                    </div>


                </div>


                <!-- BOTÕES -->

                <div class="form-actions">

                    <a href="${pageContext.request.contextPath}/ContaFinanceiraController?action=listar"
                       class="btn-secondary">

                        Cancelar

                    </a>


                    <button
                        type="submit"
                        class="btn-primary">

                        Salvar alterações

                    </button>

                </div>

            </form>

        </section>


    </main>

</div>

</body>

</html>