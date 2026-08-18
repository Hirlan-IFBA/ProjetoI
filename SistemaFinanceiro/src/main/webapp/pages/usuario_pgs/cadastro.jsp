<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
        content="width=device-width, initial-scale=1.0">

    <title>Saldo+ | Cadastro</title>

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

        <h2>Cadastro realizado!</h2>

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

        <h2>Não foi possível realizar o cadastro</h2>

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
     PÁGINA
========================================================= -->

<div class="auth-container">


    <!-- =====================================================
         LADO ESQUERDO
    ====================================================== -->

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
                Comece a organizar suas finanças
            </h2>

            <p>
                Crie sua conta no Saldo+ e tenha
                mais controle sobre suas movimentações,
                seu saldo e sua previsão financeira.
            </p>

        </div>

    </section>


    <!-- =====================================================
         LADO DIREITO
    ====================================================== -->

    <section class="auth-box">

        <div class="form-card">


            <h2>Criar conta</h2>

            <p class="subtitle">
                Preencha seus dados para começar
            </p>


            <!-- =================================================
                 FORMULÁRIO DE CADASTRO
            ================================================== -->

            <form
                action="${pageContext.request.contextPath}/UsuarioController"
                method="post">

                <input
                    type="hidden"
                    name="action"
                    value="cadastrar">


                <!-- NOME -->

                <div class="input-group">

                    <label for="nome">
                        Nome completo
                    </label>

                    <input
                        type="text"
                        id="nome"
                        name="nome"
                        placeholder="Digite seu nome completo"
                        value="<%= request.getParameter("nome") != null ? request.getParameter("nome") : "" %>"
                        required>

                </div>


                <!-- CPF -->

                <div class="input-group">

                    <label for="cpf">
                        CPF
                    </label>

                    <input
                        type="text"
                        id="cpf"
                        name="cpf"
                        placeholder="Digite seu CPF"
                        maxlength="14"
                        value="<%= request.getParameter("cpf") != null ? request.getParameter("cpf") : "" %>"
                        required>

                </div>


                <!-- EMAIL -->

                <div class="input-group">

                    <label for="email">
                        E-mail
                    </label>

                    <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Digite seu e-mail"
                        value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>"
                        required>

                </div>


                <!-- SENHA -->

                <div class="input-group">

                    <label for="senha">
                        Senha
                    </label>

                    <input
                        type="password"
                        id="senha"
                        name="senha"
                        placeholder="Crie uma senha"
                        required>

                </div>


                <!-- CONFIRMAR SENHA -->

                <div class="input-group">

                    <label for="confirmarSenha">
                        Confirmar senha
                    </label>

                    <input
                        type="password"
                        id="confirmarSenha"
                        name="confirmarSenha"
                        placeholder="Digite a senha novamente"
                        required>

                </div>


                <!-- BOTÃO -->

                <button
                    type="submit"
                    class="btn-primary">

                    Cadastrar

                </button>

            </form>


            <!-- =================================================
                 VOLTAR PARA LOGIN
            ================================================== -->

            <p class="redirect">

                Já possui uma conta?

                <a
                    href="${pageContext.request.contextPath}/pages/usuario_pgs/acesso.jsp">

                    Entrar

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