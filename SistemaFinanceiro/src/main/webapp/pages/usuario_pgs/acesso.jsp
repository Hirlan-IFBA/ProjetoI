<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
        content="width=device-width, initial-scale=1.0">

    <title>Saldo+ | Login</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/pages/usuario_pgs/auth.css">

</head>

<body>

<%
    String sucesso = (String) request.getAttribute("sucesso");
    String erro = (String) request.getAttribute("erro");
%>


<!-- =========================================================
     MODAL DE SUCESSO
========================================================= -->

<% if (sucesso != null) { %>

<div class="modal-overlay" id="modal">

    <div class="modal-box">

        <div class="modal-icon success">
            ✓
        </div>

        <h2>Sucesso!</h2>

        <p>
            <%= sucesso %>
        </p>

        <button
            type="button"
            class="modal-button"
            onclick="fecharModal()">

            OK

        </button>

    </div>

</div>

<% } %>


<!-- =========================================================
     MODAL DE ERRO
========================================================= -->

<% if (erro != null) { %>

<div class="modal-overlay" id="modal">

    <div class="modal-box">

        <div class="modal-icon error">
            !
        </div>

        <h2>Não foi possível realizar a operação</h2>

        <p>
            <%= erro %>
        </p>

        <button
            type="button"
            class="modal-button error-button"
            onclick="fecharModal()">

            OK

        </button>

    </div>

</div>

<% } %>


<!-- =========================================================
     PÁGINA DE LOGIN
========================================================= -->

<div class="auth-container">


    <!-- LADO ESQUERDO -->

    <section class="auth-info">

        <div class="logo">

            <h1>
                Saldo<span>+</span>
            </h1>

            <p>
                Controle seu presente.
                Planeje seu futuro.
            </p>

        </div>


        <div class="info-content">

            <h2>
                Organize suas finanças de forma simples
            </h2>

            <p>
                Acesse sua conta para controlar
                movimentações, acompanhar seu saldo
                atual e visualizar sua previsão
                de saldo futuro.
            </p>

        </div>

    </section>


    <!-- LADO DIREITO -->

    <section class="auth-box">

        <div class="form-card">


            <h2>Entrar</h2>

            <p class="subtitle">
                Acesse sua conta do Saldo+
            </p>


            <!-- LOGIN -->

            <form
                action="${pageContext.request.contextPath}/UsuarioController"
                method="post">

                <input
                    type="hidden"
                    name="action"
                    value="login">


                <div class="input-group">

                    <label for="email">
                        E-mail
                    </label>

                    <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Digite seu e-mail"
                        required>

                </div>


                <div class="input-group">

                    <label for="senha">
                        Senha
                    </label>

                    <input
                        type="password"
                        id="senha"
                        name="senha"
                        placeholder="Digite sua senha"
                        required>

                </div>


                <div class="form-options">

                    <label>

                        <input
                            type="checkbox"
                            name="lembrar">

                        Lembrar-me

                    </label>


                    <a href="#">
                        Esqueci minha senha
                    </a>

                </div>


                <button
                    type="submit"
                    class="btn-primary">

                    Entrar

                </button>

            </form>


            <p class="redirect">

                Ainda não tem conta?

                <a
                    href="${pageContext.request.contextPath}/pages/usuario_pgs/cadastro.jsp">

                    Cadastre-se

                </a>

            </p>


        </div>

    </section>

</div>


<script>

function fecharModal() {

    const modal = document.getElementById("modal");

    if (modal) {
        modal.remove();
    }

}

</script>

</body>

</html>