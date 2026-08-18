<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList"%>
<%@ page import="br.com.SaldoPlus.Model.TransferenciaModel"%>
<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel"%>
<%@ page import="br.com.SaldoPlus.Model.CategoriaModel"%>
<%@ page import="br.com.SaldoPlus.Model.UsuarioModel"%>

<%
TransferenciaModel transferencia =
(TransferenciaModel) request.getAttribute("transferencia");

ArrayList<ContaFinanceiraModel> contas =
    (ArrayList<ContaFinanceiraModel>)
    request.getAttribute("listaContas");

ArrayList<CategoriaModel> categorias =
    (ArrayList<CategoriaModel>)
    request.getAttribute("listaCategorias");

UsuarioModel usuario =
    (UsuarioModel) session.getAttribute("usuario");

if (contas == null) {
    contas = new ArrayList<>();
}

if (categorias == null) {
    categorias = new ArrayList<>();
}

String erro =
    (String) request.getAttribute("erro");


%>

<!DOCTYPE html>

<html lang="pt-BR">

<head>


<meta charset="UTF-8">

<meta name="viewport"
      content="width=device-width, initial-scale=1.0">

<title>Saldo+ | Editar Movimentação</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/pages/dashboard_pgs/style.css">


</head>

<body>

<div class="app">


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
        
         <a href="${pageContext.request.contextPath}/TransferenciaController?action=listar"
           class="active">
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

                <%
                    String inicial = "U";

                    if (usuario != null &&
                        usuario.getNome() != null &&
                        !usuario.getNome().isEmpty()) {

                        inicial =
                            usuario.getNome()
                                   .substring(0, 1)
                                   .toUpperCase();
                    }
                %>

                <%= inicial %>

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


<main class="main-content">

    <header class="topbar">

        <div>

            <h2>
                Editar Movimentação
            </h2>

            <p>
                Altere os dados da movimentação cadastrada.
            </p>

        </div>

        <div class="actions">

            <a href="${pageContext.request.contextPath}/TransferenciaController?action=listar"
               class="btn-secondary">

                Voltar

            </a>

        </div>

    </header>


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


    <section class="panel">

        <div class="panel-header">

            <h3>
                Dados da movimentação
            </h3>

        </div>


        <form
            action="${pageContext.request.contextPath}/TransferenciaController"
            method="post">

            <input
                type="hidden"
                name="action"
                value="editar">

            <input
                type="hidden"
                name="id"
                value="<%= transferencia.getID_Transferencia() %>">

            <input
                type="hidden"
                name="recorrenciaID"
                value="<%= transferencia.getRecorrenciaID() != null
                    ? transferencia.getRecorrenciaID()
                    : "" %>">

            <input
                type="hidden"
                name="recorrente"
                value="<%= transferencia.isRecorrente() %>">


            <div class="form-grid">

                <!-- CONTA -->

                <div class="input-group">

                    <label for="contaFinanceiraID">
                        Conta financeira
                    </label>

                    <select
                        id="contaFinanceiraID"
                        name="contaFinanceiraID"
                        required>

                        <option value="">
                            Selecione uma conta
                        </option>

                        <%
                            for (ContaFinanceiraModel conta :
                                 contas) {
                        %>

                            <option
                                value="<%= conta.getID_ContaFinanceira() %>"
                                <%= conta.getID_ContaFinanceira()
                                     == transferencia.getContaFinanceiraID()
                                     ? "selected"
                                     : "" %>>

                                <%= conta.getNomeConta() %>

                            </option>

                        <%
                            }
                        %>

                    </select>

                </div>


                <!-- CATEGORIA -->

                <div class="input-group">

                    <label for="categoriaID">
                        Categoria
                    </label>

                    <select
                        id="categoriaID"
                        name="categoriaID"
                        required>

                        <option value="">
                            Selecione uma categoria
                        </option>

                        <%
                            for (CategoriaModel categoria :
                                 categorias) {
                        %>

                            <option
                                value="<%= categoria.getID_Categoria() %>"
                                data-tipo="<%= categoria.getTipoCategoria() %>"
                                <%= categoria.getID_Categoria()
                                     == transferencia.getCategoriaID()
                                     ? "selected"
                                     : "" %>>

                                <%= categoria.getNomeCategoria() %>

                            </option>

                        <%
                            }
                        %>

                    </select>

                </div>


                <!-- TIPO -->

                <div class="input-group">

                    <label for="tipoTransferencia">
                        Tipo
                    </label>

                    <select
                        id="tipoTransferencia"
                        name="tipoTransferencia"
                        required>

                        <option value="Entrada"
                            <%= "Entrada".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())
                                ? "selected"
                                : "" %>>

                            Entrada

                        </option>

                        <option value="Saida"
                            <%= "Saida".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())
                                ? "selected"
                                : "" %>>

                            Saída

                        </option>

                    </select>

                </div>


                <!-- STATUS -->

                <div class="input-group">

                    <label for="statusTransferencia">
                        Status
                    </label>

                    <select
                        id="statusTransferencia"
                        name="statusTransferencia"
                        required>

                        <option value="Na Conta"
                            <%= "Na Conta".equalsIgnoreCase(
                                transferencia.getStatusTransferencia())
                                ? "selected"
                                : "" %>>

                            Na Conta

                        </option>

                        <option value="Previsto"
                            <%= "Previsto".equalsIgnoreCase(
                                transferencia.getStatusTransferencia())
                                ? "selected"
                                : "" %>>

                            Previsto

                        </option>

                        <option value="Cancelado"
                            <%= "Cancelado".equalsIgnoreCase(
                                transferencia.getStatusTransferencia())
                                ? "selected"
                                : "" %>>

                            Cancelado

                        </option>

                    </select>

                </div>


                <!-- VALOR -->

                <div class="input-group">

                    <label for="valorTransferencia">
                        Valor
                    </label>

                    <input
                        type="number"
                        id="valorTransferencia"
                        name="valorTransferencia"
                        step="0.01"
                        min="0"
                        value="<%= transferencia.getValorTransferencia() %>"
                        required>

                </div>


                <!-- DATA -->

                <div class="input-group">

                    <label for="dataTransferencia">
                        Data
                    </label>

                    <input
                        type="date"
                        id="dataTransferencia"
                        name="dataTransferencia"
                        value="<%= transferencia.getDataTransferencia() %>"
                        required>

                    <small id="dataAjuda">
                        A data deve respeitar o status.
                    </small>

                </div>


                <!-- DESCRIÇÃO -->

                <div class="input-group full">

                    <label for="descTransferencia">
                        Descrição
                    </label>

                    <input
                        type="text"
                        id="descTransferencia"
                        name="descTransferencia"
                        value="<%= transferencia.getDescTransferencia() != null
                            ? transferencia.getDescTransferencia()
                            : "" %>"
                        placeholder="Ex.: Conta de energia">

                </div>


                <!-- RECORRENTE -->

                <div class="input-group full">

                    <label>
                        Recorrência
                    </label>

                    <input
                        type="text"
                        value="<%= transferencia.isRecorrente()
                            ? "Esta movimentação possui recorrência."
                            : "Movimentação não recorrente." %>"
                        disabled>

                    <small>
                        A configuração da recorrência não é alterada nesta tela.
                    </small>

                </div>


                <!-- BOTÕES -->

                <div class="input-group full">

                    <div class="form-actions">

                        <a
                            href="${pageContext.request.contextPath}/TransferenciaController?action=listar"
                            class="btn-secondary">

                            Cancelar

                        </a>

                        <button
                            type="submit"
                            class="btn-primary">

                            Salvar alterações

                        </button>

                    </div>

                </div>

            </div>

        </form>

    </section>

</main>


</div>

<script>

const tipoTransferencia =
    document.getElementById("tipoTransferencia");

const categoriaID =
    document.getElementById("categoriaID");

const statusTransferencia =
    document.getElementById("statusTransferencia");

const dataTransferencia =
    document.getElementById("dataTransferencia");


function normalizarTipo(texto) {

    return texto
        .normalize("NFD")
        .replace(/[\u0300-\u036f]/g, "")
        .trim()
        .toLowerCase();
}


function atualizarCategorias() {

    const tipo =
        normalizarTipo(
            tipoTransferencia.value
        );

    const opcoes =
        categoriaID.querySelectorAll("option");

    opcoes.forEach(function(opcao) {

        if (opcao.value === "") {
            return;
        }

        const tipoCategoria =
            normalizarTipo(
                opcao.dataset.tipo || ""
            );

        opcao.hidden =
            tipoCategoria !== tipo;
    });


    /*
     * Se a categoria atualmente selecionada
     * não for compatível, limpa.
     */

    const selecionada =
        categoriaID.options[
            categoriaID.selectedIndex
        ];

    if (
        selecionada &&
        selecionada.value !== "" &&
        selecionada.hidden
    ) {

        categoriaID.value = "";
    }
}


function atualizarData() {

    const agora =
        new Date();

    const ano =
        agora.getFullYear();

    const mes =
        String(
            agora.getMonth() + 1
        ).padStart(2, "0");

    const dia =
        String(
            agora.getDate()
        ).padStart(2, "0");

    const hoje =
        ano + "-" + mes + "-" + dia;


    /*
     * Cancelado pode manter a data original.
     */

    if (
        statusTransferencia.value ===
        "Cancelado"
    ) {

        dataTransferencia.removeAttribute("min");
        dataTransferencia.removeAttribute("max");

        return;
    }


    /*
     * Na Conta → hoje ou passado.
     */

    if (
        statusTransferencia.value ===
        "Na Conta"
    ) {

        dataTransferencia.removeAttribute("min");
        dataTransferencia.max = hoje;

        return;
    }


    /*
     * Previsto → futuro.
     */

    if (
        statusTransferencia.value ===
        "Previsto"
    ) {

        const amanha =
            new Date();

        amanha.setDate(
            amanha.getDate() + 1
        );

        const anoA =
            amanha.getFullYear();

        const mesA =
            String(
                amanha.getMonth() + 1
            ).padStart(2, "0");

        const diaA =
            String(
                amanha.getDate()
            ).padStart(2, "0");

        dataTransferencia.min =
            anoA + "-" + mesA + "-" + diaA;

        dataTransferencia.removeAttribute("max");
    }
}


tipoTransferencia.addEventListener(
    "change",
    atualizarCategorias
);

statusTransferencia.addEventListener(
    "change",
    atualizarData
);

atualizarCategorias();
atualizarData();

</script>

</body>

</html>
