
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="br.com.SaldoPlus.Model.CategoriaModel" %>

<%
    String erroCategoria =
            (String) session.getAttribute("erroCategoria");

    String sucessoCategoria =
            (String) session.getAttribute("sucessoCategoria");

    session.removeAttribute("erroCategoria");
    session.removeAttribute("sucessoCategoria");
%>

<%
    ArrayList<CategoriaModel> listaCategorias =
        (ArrayList<CategoriaModel>) request.getAttribute("listaCategorias");

    if (listaCategorias == null) {
        listaCategorias = new ArrayList<CategoriaModel>();
    }

    int totalCategorias = listaCategorias.size();
    int totalEntradas = 0;
    int totalSaidas = 0;

    for (CategoriaModel categoria : listaCategorias) {

        if ("Entrada".equalsIgnoreCase(categoria.getTipoCategoria())) {
            totalEntradas++;
        }

        if ("Saída".equalsIgnoreCase(categoria.getTipoCategoria())) {
            totalSaidas++;
        }
    }
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Saldo+ | Categorias</title>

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

        <p>Controle financeiro</p>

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

        <a href="${pageContext.request.contextPath}/CategoriaController?action=listar"
           class="active">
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

                <%
                    String nomeUsuario = "Usuário";

                    if (session.getAttribute("usuario") != null) {

                        br.com.SaldoPlus.Model.UsuarioModel usuario =
                            (br.com.SaldoPlus.Model.UsuarioModel)
                            session.getAttribute("usuario");

                        if (usuario.getNome() != null &&
                            !usuario.getNome().isEmpty()) {

                            nomeUsuario = usuario.getNome();
                        }
                    }

                    String inicial =
                        nomeUsuario.substring(0, 1).toUpperCase();
                %>

                <%= inicial %>

            </div>


            <div class="user-info">

                <strong>
                    <%= nomeUsuario %>
                </strong>

                <%
                    if (session.getAttribute("usuario") != null) {

                        br.com.SaldoPlus.Model.UsuarioModel usuario =
                            (br.com.SaldoPlus.Model.UsuarioModel)
                            session.getAttribute("usuario");
                %>

                    <span>
                        <%= usuario.getEmail() %>
                    </span>

                <%
                    }
                %>

                <small>
                    Logado
                </small>

            </div>

        </div>


        <!-- AÇÕES DA CONTA -->

        <div class="sidebar-actions">

            <a
                href="${pageContext.request.contextPath}/ConfiguracaoController?action=abrir">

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
         CONTEÚDO PRINCIPAL
         ===================================================== -->

    <main class="main-content">


        <!-- TOPO -->

        <header class="topbar">

            <div>

                <h2>
                    Categorias
                </h2>

                <p>
                    Organize entradas e saídas.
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
             CARDS
             ================================================= -->

        <section class="cards">


            <div class="card">

                <p>
                    Total de Categorias
                </p>

                <h3>
                    <%= totalCategorias %>
                </h3>

                <span>
                    Entrada e saída
                </span>

            </div>


            <div class="card">

                <p>
                    Categorias de Entrada
                </p>

                <h3>
                    <%= totalEntradas %>
                </h3>

                <span class="positive">
                    Receitas
                </span>

            </div>


            <div class="card">

                <p>
                    Categorias de Saída
                </p>

                <h3>
                    <%= totalSaidas %>
                </h3>

                <span class="negative">
                    Despesas
                </span>

            </div>


            <div class="card">

                <p>
                    Total cadastradas
                </p>

                <h3>
                    <%= totalCategorias %>
                </h3>

                <span>
                    Categorias disponíveis
                </span>

            </div>


        </section>


        <!-- =================================================
             FORMULÁRIO
             ================================================= -->

        <section class="panel">

            <div class="panel-header">

                <h3>
                    Cadastrar Categoria
                </h3>

            </div>


            <form action="<%= request.getContextPath() %>/CategoriaController"
                  method="post">


                <input type="hidden"
                       name="action"
                       value="adicionar">


                <div class="form-grid">


                    <!-- NOME -->

                    <div class="input-group">

                        <label for="nomeCategoria">
                            Nome da categoria
                        </label>

                        <input
                            type="text"
                            id="nomeCategoria"
                            name="nomeCategoria"
                            placeholder="Ex: Alimentação"
                            required>

                    </div>


                    <!-- TIPO -->

                    <div class="input-group">

                        <label for="tipoCategoria">
                            Tipo
                        </label>

                        <select
                            id="tipoCategoria"
                            name="tipoCategoria"
                            required>

                            <option value="Entrada">
                                Entrada
                            </option>

                            <option value="Saída">
                                Saída
                            </option>

                        </select>

                    </div>


                    <!-- DESCRIÇÃO -->

                    <div class="input-group full">

                        <label for="descCategoria">
                            Descrição
                        </label>

                        <textarea
                            id="descCategoria"
                            name="descCategoria"
                            placeholder="Descrição opcional da categoria"></textarea>

                    </div>


                </div>


                <div class="form-actions">

                    <button
                        class="btn-primary"
                        type="submit">

                        Salvar Categoria

                    </button>

                </div>

            </form>

        </section>


        <!-- =================================================
             LISTAS DE CATEGORIAS
             ================================================= -->

        <section class="dashboard-grid">


            <!-- ENTRADAS -->

            <div class="panel">

                <h3>
                    Categorias de Entrada
                </h3>


                <%
                    boolean encontrouEntrada = false;

                    for (CategoriaModel categoria : listaCategorias) {

                        if ("Entrada".equalsIgnoreCase(
                                categoria.getTipoCategoria())) {

                            encontrouEntrada = true;
                %>

                    <div class="category-row">

                        <div>

                            <strong>
                                <%= categoria.getNomeCategoria() %>
                            </strong>

                            <p>

                                <%
                                    String descricao =
                                        categoria.getDescCategoria();

                                    if (descricao == null ||
                                        descricao.trim().isEmpty()) {

                                        descricao = "Sem descrição";
                                    }
                                %>

                                <%= descricao %>

                            </p>

                        </div>


                        <div style="display:flex; align-items:center; gap:8px;">

                            <span class="badge green">
                                Entrada
                            </span>


                            <form
                                action="<%= request.getContextPath() %>/CategoriaController"
                                method="post"
                                style="display:inline;">

                                <input
                                    type="hidden"
                                    name="action"
                                    value="deletar">

                                <input
                                    type="hidden"
                                    name="id"
                                    value="<%= categoria.getID_Categoria() %>">

                                <button
                                    type="submit"
                                    class="btn-danger"
                                    onclick="return confirm('Deseja realmente excluir esta categoria?');">

                                    Excluir

                                </button>

                            </form>

                        </div>

                    </div>

                <%
                        }
                    }

                    if (!encontrouEntrada) {
                %>

                    <p style="color:var(--muted); font-size:11px; padding:10px 0;">

                        Nenhuma categoria de entrada.

                    </p>

                <%
                    }
                %>


            </div>


            <!-- SAÍDAS -->

            <div class="panel">

                <h3>
                    Categorias de Saída
                </h3>


                <%
                    boolean encontrouSaida = false;

                    for (CategoriaModel categoria : listaCategorias) {

                        if ("Saída".equalsIgnoreCase(
                                categoria.getTipoCategoria())) {

                            encontrouSaida = true;
                %>

                    <div class="category-row">

                        <div>

                            <strong>
                                <%= categoria.getNomeCategoria() %>
                            </strong>

                            <p>

                                <%
                                    String descricao =
                                        categoria.getDescCategoria();

                                    if (descricao == null ||
                                        descricao.trim().isEmpty()) {

                                        descricao = "Sem descrição";
                                    }
                                %>

                                <%= descricao %>

                            </p>

                        </div>


                        <div style="display:flex; align-items:center; gap:8px;">

                            <span class="badge red">
                                Saída
                            </span>


                            <form
                                action="<%= request.getContextPath() %>/CategoriaController"
                                method="post"
                                style="display:inline;">

                                <input
                                    type="hidden"
                                    name="action"
                                    value="deletar">

                                <input
                                    type="hidden"
                                    name="id"
                                    value="<%= categoria.getID_Categoria() %>">

                                <button
                                    type="submit"
                                    class="btn-danger"
                                    onclick="return confirm('Deseja realmente excluir esta categoria?');">

                                    Excluir

                                </button>

                            </form>

                        </div>

                    </div>

                <%
                        }
                    }

                    if (!encontrouSaida) {
                %>

                    <p style="color:var(--muted); font-size:11px; padding:10px 0;">

                        Nenhuma categoria de saída.

                    </p>

                <%
                    }
                %>


            </div>

        </section>


    </main>

</div>
<%
    if (erroCategoria != null ||
        sucessoCategoria != null) {
%>

<div id="modalCategoria">

    <div id="modalCategoriaConteudo">

        <%
            if (erroCategoria != null) {
        %>

            <div class="modalCategoriaIcone erroCategoria">
                !
            </div>

            <h2>
                Não foi possível excluir
            </h2>

            <p>
                <%= erroCategoria %>
            </p>

        <%
            } else {
        %>

            <div class="modalCategoriaIcone sucessoCategoria">
                ✓
            </div>

            <h2>
                Sucesso
            </h2>

            <p>
                <%= sucessoCategoria %>
            </p>

        <%
            }
        %>

        <button
            type="button"
            onclick="fecharModalCategoria()">

            OK

        </button>

    </div>

</div>

<style>

#modalCategoria {

    position: fixed;

    inset: 0;

    background: rgba(0, 0, 0, 0.50);

    display: flex;

    align-items: center;

    justify-content: center;

    z-index: 999999;
}

#modalCategoriaConteudo {

    width: 420px;

    max-width: 90%;

    background: white;

    border-radius: 16px;

    padding: 30px;

    text-align: center;

    box-shadow:
        0 20px 50px rgba(0,0,0,0.25);
}

#modalCategoriaConteudo h2 {

    margin: 15px 0 10px;
}

#modalCategoriaConteudo p {

    color: #666;

    font-size: 14px;

    line-height: 1.5;

    margin-bottom: 25px;
}

#modalCategoriaConteudo button {

    border: none;

    padding: 10px 25px;

    border-radius: 8px;

    background: #2563eb;

    color: white;

    cursor: pointer;

    font-size: 14px;
}

.modalCategoriaIcone {

    width: 60px;

    height: 60px;

    margin: auto;

    border-radius: 50%;

    display: flex;

    align-items: center;

    justify-content: center;

    font-size: 28px;

    font-weight: bold;
}

.erroCategoria {

    background: #fee2e2;

    color: #dc2626;
}

.sucessoCategoria {

    background: #dcfce7;

    color: #16a34a;
}

</style>

<script>

function fecharModalCategoria() {

    const modal =
        document.getElementById(
            "modalCategoria"
        );

    if (modal) {

        modal.remove();
    }
}

</script>

<%
    }
%>

</body>

</html>

