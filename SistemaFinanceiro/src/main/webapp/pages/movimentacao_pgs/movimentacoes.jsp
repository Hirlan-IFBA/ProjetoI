<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList" %>
<%@ page import="br.com.SaldoPlus.Model.TransferenciaModel" %>
<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel" %>
<%@ page import="br.com.SaldoPlus.Model.CategoriaModel" %>
<%@ page import="br.com.SaldoPlus.Model.UsuarioModel" %>

<%
ArrayList<TransferenciaModel> listaTransferencias =
(ArrayList<TransferenciaModel>) request.getAttribute("listaTransferencias");

ArrayList<ContaFinanceiraModel> listaContas =
    (ArrayList<ContaFinanceiraModel>) request.getAttribute("listaContas");

ArrayList<CategoriaModel> listaCategorias =
    (ArrayList<CategoriaModel>) request.getAttribute("listaCategorias");

UsuarioModel usuario =
    (UsuarioModel) session.getAttribute("usuario");

if (listaTransferencias == null) {
    listaTransferencias = new ArrayList<>();
}

if (listaContas == null) {
    listaContas = new ArrayList<>();
}

if (listaCategorias == null) {
    listaCategorias = new ArrayList<>();
}


%>

<!DOCTYPE html>

<html lang="pt-BR">

<head>


<meta charset="UTF-8">

<meta name="viewport"
      content="width=device-width, initial-scale=1.0">

<title>Saldo+ | Movimentações</title>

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
                    String iniciais = "U";

                    if (usuario != null &&
                        usuario.getNome() != null &&
                        !usuario.getNome().isEmpty()) {

                        String nome = usuario.getNome();

                        iniciais =
                            nome.substring(0, 1).toUpperCase();
                    }
                %>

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
                Movimentações
            </h2>

            <p>
                Consulte os lançamentos cadastrados.
            </p>

        </div>


        <div class="actions">

    <button
        type="button"
        class="btn-secondary"
        onclick="exportarExcel()">

        Exportar Excel

    </button>


    <a
        href="${pageContext.request.contextPath}/TransferenciaController?action=novo"
        class="btn-primary">

        + Nova Movimentação

    </a>

</div>

    </header>


    <!-- =================================================
         FILTROS
         ================================================= -->

    <section class="panel">

    <div class="panel-header">

        <h3>
            Filtros
        </h3>

    </div>


    <form
        id="formFiltros"
        action="${pageContext.request.contextPath}/TransferenciaController"
        method="get">

        <input
            type="hidden"
            name="action"
            value="filtro">


        <div class="filters">

    <!-- CONTA -->
    <select name="idConta">
        <option value="">Todas as contas</option>

        <%
            String filtroConta =
                (String) request.getAttribute("filtroConta");

            for (ContaFinanceiraModel conta : listaContas) {
        %>

            <option
                value="<%= conta.getID_ContaFinanceira() %>"
                <%= String.valueOf(
                        conta.getID_ContaFinanceira()
                   ).equals(filtroConta)
                        ? "selected"
                        : "" %>>

                <%= conta.getNomeConta() %>

            </option>

        <%
            }
        %>
    </select>


    <!-- TIPO -->
    <select name="tipo">
        <option value="">Todos os tipos</option>

        <option
            value="Entrada"
            <%= "Entrada".equals(
                    request.getAttribute("filtroTipo"))
                    ? "selected"
                    : "" %>>
            Entrada
        </option>

        <option
            value="Saida"
            <%= "Saida".equals(
                    request.getAttribute("filtroTipo"))
                    ? "selected"
                    : "" %>>
            Saída
        </option>
    </select>


    <!-- STATUS -->
    <select name="status">
        <option value="">Todos os status</option>

        <option
            value="Na Conta"
            <%= "Na Conta".equals(
                    request.getAttribute("filtroStatus"))
                    ? "selected"
                    : "" %>>
            Na Conta
        </option>

        <option
            value="Previsto"
            <%= "Previsto".equals(
                    request.getAttribute("filtroStatus"))
                    ? "selected"
                    : "" %>>
            Previsto
        </option>

        <option
            value="Cancelado"
            <%= "Cancelado".equals(
                    request.getAttribute("filtroStatus"))
                    ? "selected"
                    : "" %>>
            Cancelado
        </option>
    </select>


    <!-- CATEGORIA -->
    <select
        name="categoriaId"
        id="filtroCategoria">

        <option value="">
            Todas as categorias
        </option>

        <%
            String filtroCategoria =
                (String) request.getAttribute(
                    "filtroCategoria"
                );

            for (CategoriaModel categoria :
                    listaCategorias) {
        %>

            <option
                value="<%= categoria.getID_Categoria() %>"
                data-tipo="<%= categoria.getTipoCategoria() %>"
                <%= String.valueOf(
                        categoria.getID_Categoria()
                   ).equals(filtroCategoria)
                        ? "selected"
                        : "" %>>

                <%= categoria.getNomeCategoria() %>

            </option>

        <%
            }
        %>

    </select>

	<!-- PERÍODO -->

    <div class="periodo-filtro">

    <label for="mesInicio">
        
    </label>

    <input
        type="month"
        id="mesInicio"
        name="mesInicio"
        value="<%= request.getAttribute("filtroMesInicio") != null
                ? request.getAttribute("filtroMesInicio")
                : "" %>">

    <span>
        até
    </span>

    <input
        type="month"
        id="mesFim"
        name="mesFim"
        value="<%= request.getAttribute("filtroMesFim") != null
                ? request.getAttribute("filtroMesFim")
                : "" %>">

</div>
	
</div>


<!-- =================================================
     PERÍODO
     ================================================= -->


    </form>

</section>

    <!-- =================================================
         CARDS
         ================================================= -->

    <section class="cards">


        <div class="card">

            <p>
                Entradas
            </p>

            <h3 class="positive">

                <%
                    double totalEntradas = 0;

                    for (TransferenciaModel transferencia :
                         listaTransferencias) {

                        if ("Entrada".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())) {

                            totalEntradas +=
                                transferencia.getValorTransferencia();
                        }
                    }
                %>

                R$ <%= String.format("%.2f", totalEntradas)
                        .replace(".", ",") %>

            </h3>

            <span>
                Total cadastrado
            </span>

        </div>


        <div class="card">

            <p>
                Saídas
            </p>

            <h3 class="negative">

                <%
                    double totalSaidas = 0;

                    for (TransferenciaModel transferencia :
                         listaTransferencias) {

                        if ("Saida".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())
                            ||
                            "Saída".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())) {

                            totalSaidas +=
                                transferencia.getValorTransferencia();
                        }
                    }
                %>

                R$ <%= String.format("%.2f", totalSaidas)
                        .replace(".", ",") %>

            </h3>

            <span>
                Total cadastrado
            </span>

        </div>


        <div class="card">

            <p>
                Recorrentes
            </p>

            <h3 class="warning">

                <%
                    int totalRecorrentes = 0;

                    for (TransferenciaModel transferencia :
                         listaTransferencias) {

                        if (transferencia.isRecorrente()) {
                            totalRecorrentes++;
                        }
                    }
                %>

                <%= totalRecorrentes %>

            </h3>

            <span>
                Movimentações recorrentes
            </span>

        </div>


        <div class="card">

            <p>
                Movimentações
            </p>

            <h3>

                <%= listaTransferencias.size() %>

            </h3>

            <span>
                Registros cadastrados
            </span>

        </div>

    </section>


    <!-- =================================================
         TABELA
         ================================================= -->

    <section class="panel">

        <div class="panel-header">

            <h3>
                Movimentações Cadastradas
            </h3>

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
                            Conta
                        </th>

                        <th>
                            Categoria
                        </th>

                        <th>
                            Data
                        </th>

                        <th>
                            Status
                        </th>

                        <th>
                            Recorrente
                        </th>

                        <th>
                            Valor
                        </th>

                        <th>
                            Ações
                        </th>

                    </tr>

                </thead>


                <tbody>


                <%
                    for (TransferenciaModel transferencia :
                         listaTransferencias) {

                        String nomeConta = "-";
                        String nomeCategoria = "-";


                        /*
                         * Procura a conta correspondente
                         */

                        for (ContaFinanceiraModel conta :
                             listaContas) {

                            if (conta.getID_ContaFinanceira()
                                == transferencia.getContaFinanceiraID()) {

                                nomeConta =
                                    conta.getNomeConta();

                                break;
                            }
                        }


                        /*
                         * Procura a categoria correspondente
                         */

                        for (CategoriaModel categoria :
                             listaCategorias) {

                            if (categoria.getID_Categoria()
                                == transferencia.getCategoriaID()) {

                                nomeCategoria =
                                    categoria.getNomeCategoria();

                                break;
                            }
                        }


                        String classeValor =
                            "Entrada".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())
                            ? "income"
                            : "expense";


                        String sinal =
                            "Entrada".equalsIgnoreCase(
                                transferencia.getTipoTransferencia())
                            ? "+"
                            : "-";
                %>


                    <tr>


                        <!-- DESCRIÇÃO -->

                        <td>

                            <strong>

                                <%= transferencia.getDescTransferencia()
                                    != null &&
                                   !transferencia.getDescTransferencia().isEmpty()
                                   ?
                                   transferencia.getDescTransferencia()
                                   :
                                   "Sem descrição"
                                %>

                            </strong>

                        </td>


                        <!-- TIPO -->

                        <td>

                            <%= transferencia.getTipoTransferencia() %>

                        </td>


                        <!-- CONTA -->

                        <td>

                            <%= nomeConta %>

                        </td>


                        <!-- CATEGORIA -->

                        <td>

                            <%= nomeCategoria %>

                        </td>


                        <!-- DATA -->

                        <td>

                            <%= transferencia.getDataTransferencia() %>

                        </td>


                        <!-- STATUS -->

                        <td>

                            <%
                                String classeStatus =
                                    "Previsto".equalsIgnoreCase(
                                        transferencia.getStatusTransferencia())
                                    ? "previsto"
                                    :
                                    "Na Conta".equalsIgnoreCase(
                                        transferencia.getStatusTransferencia())
                                    ? "conta"
                                    :
                                    "Cancelado".equalsIgnoreCase(
                                        transferencia.getStatusTransferencia())
                                    ? "cancelado"
                                    : "";
                            %>

                            <span class="status <%= classeStatus %>">

                                <%= transferencia.getStatusTransferencia() %>

                            </span>

                        </td>


                        <!-- RECORRÊNCIA -->

                        <td>

                            <%
                                if (transferencia.isRecorrente()) {
                            %>

                                <span class="badge green">
                                    Sim
                                </span>

                            <%
                                } else {
                            %>

                                <span class="badge blue">
                                    Não
                                </span>

                            <%
                                }
                            %>

                        </td>


                        <!-- VALOR -->

                        <td class="<%= classeValor %>">

                            <%= sinal %>
                            R$
                            <%= String.format(
                                    "%.2f",
                                    transferencia.getValorTransferencia()
                                ).replace(".", ",")
                            %>

                        </td>


                        <!-- AÇÕES -->

                        <td>

                            <a
                                href="${pageContext.request.contextPath}/TransferenciaController?action=editar&id=<%= transferencia.getID_Transferencia() %>"
                                class="btn-secondary">

                                Editar

                            </a>


                            <form
                                action="${pageContext.request.contextPath}/TransferenciaController"
                                method="post"
                                style="display:inline;">

                                <input
                                    type="hidden"
                                    name="action"
                                    value="deletar">

                                <input
                                    type="hidden"
                                    name="id"
                                    value="<%= transferencia.getID_Transferencia() %>">

                                <button
                                    type="submit"
                                    class="btn-danger"
                                    onclick="return confirm('Deseja realmente excluir esta movimentação?');">

                                    Excluir

                                </button>

                            </form>

                        </td>


                    </tr>


                <%
                    }


                    if (listaTransferencias.isEmpty()) {
                %>


                    <tr>

                        <td
                            colspan="9"
                            style="text-align:center; color:var(--muted); padding:20px;">

                            Nenhuma movimentação encontrada.

                        </td>

                    </tr>


                <%
                    }
                %>


                </tbody>

            </table>

        </div>

    </section>


</main>

</div>


<script>

document.addEventListener("DOMContentLoaded", function () {

    const form =
        document.getElementById("formFiltros");

    if (!form) {
        console.error(
            "formFiltros não foi encontrado."
        );
        return;
    }


    const filtroTipo =
        form.querySelector(
            'select[name="tipo"]'
        );

    const filtroCategoria =
        document.getElementById(
            "filtroCategoria"
        );

    const mesInicio =
        document.getElementById(
            "mesInicio"
        );

    const mesFim =
        document.getElementById(
            "mesFim"
        );


    /*
     * =====================================================
     * APLICAR FILTRO
     * =====================================================
     */

    function aplicarFiltro() {

        form.submit();
    }


    /*
     * =====================================================
     * FILTRAR CATEGORIAS PELO TIPO
     * =====================================================
     */

    function atualizarCategorias() {

        const tipo =
            filtroTipo.value;


        for (
            let i = 0;
            i < filtroCategoria.options.length;
            i++
        ) {

            const option =
                filtroCategoria.options[i];


            /*
             * Todas as categorias
             */

            if (option.value === "") {

                option.hidden = false;

                continue;
            }


            const tipoCategoria =
                option.dataset.tipo;


            /*
             * Nenhum tipo selecionado
             */

            if (!tipo) {

                option.hidden = false;

                continue;
            }


            /*
             * Entrada
             */

            if (tipo === "Entrada") {

                option.hidden =
                    tipoCategoria !== "Entrada";
            }


            /*
             * Saída
             */

            else if (tipo === "Saida") {

                option.hidden =
                    tipoCategoria !== "Saida"
                    && tipoCategoria !== "Saída";
            }
        }


        /*
         * Se a categoria selecionada
         * ficou incompatível, limpa.
         */

        const selecionada =
            filtroCategoria.options[
                filtroCategoria.selectedIndex
            ];


        if (
            selecionada &&
            selecionada.hidden
        ) {

            filtroCategoria.value = "";
        }
    }


    /*
     * =====================================================
     * TODOS OS SELECTS
     * =====================================================
     */

    const selects =
        form.querySelectorAll(
            "select"
        );


    selects.forEach(function (select) {

        select.addEventListener(
            "change",
            function () {

                if (
                    select.name === "tipo"
                ) {

                    atualizarCategorias();
                }


                aplicarFiltro();
            }
        );

    });


    /*
     * =====================================================
     * MÊS INICIAL
     * =====================================================
     */

    mesInicio.addEventListener(
        "change",
        function () {

            if (!mesInicio.value) {
                return;
            }


            /*
             * Se existe mês final,
             * ele não pode ser anterior.
             */

            if (
                mesFim.value &&
                mesFim.value < mesInicio.value
            ) {

                alert(
                    "O mês final não pode ser anterior ao mês inicial."
                );

                mesFim.value = "";

                return;
            }


            aplicarFiltro();
        }
    );


    /*
     * =====================================================
     * MÊS FINAL
     * =====================================================
     */

    mesFim.addEventListener(
        "change",
        function () {

            /*
             * Não permite selecionar o final
             * sem informar o início.
             */

            if (!mesInicio.value) {

                alert(
                    "Selecione primeiro o mês inicial."
                );

                mesFim.value = "";

                mesInicio.focus();

                return;
            }


            /*
             * Verifica a ordem.
             */

            if (
                mesFim.value < mesInicio.value
            ) {

                alert(
                    "O mês final não pode ser anterior ao mês inicial."
                );

                mesFim.value = "";

                return;
            }


            aplicarFiltro();
        }
    );


    /*
     * =====================================================
     * INICIALIZAÇÃO
     * =====================================================
     */

    atualizarCategorias();

});

</script>

<script>

function exportarExcel() {

    const form =
        document.getElementById("formFiltros");

    if (!form) {

        alert(
            "Não foi possível localizar os filtros."
        );

        return;
    }


    const parametros =
        new URLSearchParams(
            new FormData(form)
        );


    parametros.set(
        "action",
        "relatorioExcel"
    );


    const url =
        "${pageContext.request.contextPath}"
        + "/TransferenciaController?"
        + parametros.toString();


    window.location.href =
        url;
}

</script>

</body>

</html>
