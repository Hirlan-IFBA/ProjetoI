<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="br.com.SaldoPlus.Model.UsuarioModel" %>

<%
    UsuarioModel usuario =
        (UsuarioModel) request.getAttribute("usuario");

    if (usuario == null) {

        response.sendRedirect(
            request.getContextPath()
            + "/UsuarioController?action=login"
        );

        return;
    }

    String erro =
        (String) request.getAttribute("erro");

    String sucesso =
        (String) request.getAttribute("sucesso");

    String inicial = "U";

    if (usuario.getNome() != null &&
        !usuario.getNome().isEmpty()) {

        inicial =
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
        Saldo+ | Configurações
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

        <a href="${pageContext.request.contextPath}/TransferenciaController?action=previsao">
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

            <a
                href="${pageContext.request.contextPath}/ConfiguracaoController?action=abrir"
                class="active">

                Configurações

            </a>


            <a
                href="${pageContext.request.contextPath}/UsuarioController?action=sair">

                Sair

            </a>

        </div>

    </div>

</aside>
    <!-- =====================================================
         CONTEÚDO
         ===================================================== -->

    <main class="main-content">

        <header class="topbar">

            <div>

                <h2>
                    Configurações
                </h2>

                <p>
                    Gerencie seus dados e preferências.
                </p>

            </div>

        </header>


        <!-- =================================================
             MENSAGENS
             ================================================= -->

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


        <% if (sucesso != null) { %>

            <div class="scenario-box"
                 style="background:#dcfce7;
                        border-color:#bbf7d0;
                        border-left-color:#16a34a;">

                <h4 style="color:#166534;">
                    Sucesso
                </h4>

                <p>
                    <%= sucesso %>
                </p>

            </div>

        <% } %>


        <!-- =================================================
             PERFIL
             ================================================= -->

        <section class="panel">

            <div class="panel-header">

                <h3>
                    Perfil
                </h3>

            </div>


            <form
                action="${pageContext.request.contextPath}/ConfiguracaoController"
                method="post">

                <input
                    type="hidden"
                    name="action"
                    value="atualizarPerfil">


                <div class="form-grid">

                    <div class="input-group">

                        <label for="nome">
                            Nome
                        </label>

                        <input
                            type="text"
                            id="nome"
                            name="nome"
                            value="<%= usuario.getNome() %>"
                            required>

                    </div>


                    <div class="input-group">

                        <label for="email">
                            E-mail
                        </label>

                        <input
                            type="email"
                            id="email"
                            name="email"
                            value="<%= usuario.getEmail() %>"
                            required>

                    </div>


                    <div class="input-group">

                        <label for="cpf">
                            CPF
                        </label>

                        <input
                            type="text"
                            id="cpf"
                            value="<%= usuario.getCPF() %>"
                            readonly>

                        <small>
                            O CPF não pode ser alterado.
                        </small>

                    </div>

                </div>


                <div class="form-actions">

                    <button
                        type="submit"
                        class="btn-primary">

                        Salvar alterações

                    </button>

                </div>

            </form>

        </section>


        <!-- =================================================
             SEGURANÇA
             ================================================= -->

        <section class="panel">

            <div class="panel-header">

                <h3>
                    Segurança
                </h3>

            </div>

            <section class="panel">

    <div class="panel-header">

        <h3>
            Segurança
        </h3>

    </div>


    <form
        action="${pageContext.request.contextPath}/ConfiguracaoController"
        method="post">

        <input
            type="hidden"
            name="action"
            value="alterarSenha">


        <div class="form-grid">


            <!-- SENHA ATUAL -->

            <div class="input-group">

                <label for="senhaAtual">
                    Senha atual
                </label>

                <input
                    type="password"
                    id="senhaAtual"
                    name="senhaAtual"
                    required>

            </div>


            <!-- NOVA SENHA -->

            <div class="input-group">

                <label for="novaSenha">
                    Nova senha
                </label>

                <input
                    type="password"
                    id="novaSenha"
                    name="novaSenha"
                    required>

            </div>


            <!-- CONFIRMAR -->

            <div class="input-group">

                <label for="confirmarSenha">
                    Confirmar nova senha
                </label>

                <input
                    type="password"
                    id="confirmarSenha"
                    name="confirmarSenha"
                    required>

            </div>


        </div>


        <div class="form-actions">

            <button
                type="submit"
                class="btn-primary">

                Alterar senha

            </button>

        </div>

    </form>

</section>

        </section>


        <!-- =================================================
             PREFERÊNCIAS
             ================================================= -->

        <!--  <section class="panel">

            <div class="panel-header">

                <h3>
                    Preferências
                </h3>

            </div>



        </section>-->


        <!-- =================================================
     CONTA
     ================================================= -->

<section class="panel">

    <div class="panel-header">

        <h3>
            Conta
        </h3>

    </div>


    <div class="form-actions">

        <a
            href="${pageContext.request.contextPath}/UsuarioController?action=sair"
            class="btn-secondary">

            Sair da conta

        </a>

    </div>

</section>

    </main>

</div>

</body>

</html>