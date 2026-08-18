<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList"%>
<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel"%>
<%@ page import="br.com.SaldoPlus.Model.UsuarioModel"%>

<%
ArrayList<ContaFinanceiraModel> listaContas = (ArrayList<ContaFinanceiraModel>) request.getAttribute("listaContas");

UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuario");

if (listaContas == null) {
	listaContas = new ArrayList<>();
}
%>
<%
String erro = (String) request.getAttribute("erro");
String sucesso = (String) request.getAttribute("sucesso");
%>


<!DOCTYPE html>

<html lang="pt-BR">

<head>


<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Saldo+ | Contas Financeiras</title>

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
					Dashboard </a> <a
					href="${pageContext.request.contextPath}/TransferenciaController?action=listar">
					Movimentações </a> <a
					href="${pageContext.request.contextPath}/ContaFinanceiraController?action=listar"
					class="active"> Contas </a> <a
					href="${pageContext.request.contextPath}/CategoriaController?action=listar">
					Categorias </a> <a
					href="${pageContext.request.contextPath}/TransferenciaController?action=previsao">
					Previsão </a>

			</nav>


			<!-- PARTE INFERIOR DA SIDEBAR -->

			<div class="sidebar-bottom">


				<!-- USUÁRIO -->

				<div class="user-box">

					<div class="user-avatar">

						<%
						String iniciais = "U";

						if (usuario != null && usuario.getNome() != null && !usuario.getNome().isEmpty()) {

							iniciais = usuario.getNome().substring(0, 1).toUpperCase();
						}
						%>

						<%=iniciais%>

					</div>


					<div class="user-info">

						<strong> <%=usuario != null ? usuario.getNome() : "Usuário"%>
						</strong> <span> <%=usuario != null ? usuario.getEmail() : ""%>
						</span> <small> Logado </small>

					</div>

				</div>


				<!-- AÇÕES DA CONTA -->

				<div class="sidebar-actions">

					<a
						href="${pageContext.request.contextPath}/ConfiguracaoController?action=abrir">
						Configurações </a> <a
						href="${pageContext.request.contextPath}/UsuarioController?action=sair">
						Sair </a>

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

					<h2>Contas Financeiras</h2>

					<p>Gerencie as contas usadas no saldo.</p>

				</div>


				<div class="actions">

					<a
						href="${pageContext.request.contextPath}/TransferenciaController?action=novo"
						class="btn-primary"> + Nova Movimentação </a>

				</div>

			</header>


			<!-- =================================================
         CARDS
         ================================================= -->

			<section class="cards">	


				<!-- TOTAL -->

				<div class="card">

					<p>Total em Contas</p>

					<h3>

						<%
						Double totalSaldoAtual = (Double) request.getAttribute("totalSaldoAtual");

						if (totalSaldoAtual == null) {
							totalSaldoAtual = 0.0;
						}
						%>

						R$
						<%=String.format("%.2f", totalSaldoAtual).replace(".", ",")%>

					</h3>

					<span class="positive"> <%=listaContas.size()%> conta<%=listaContas.size() == 1 ? "" : "s"%>

					</span>

				</div>


				<!-- MAIOR SALDO -->

				<div class="card">

					<p>Maior Saldo</p>

					<%
    Double maiorSaldoAtual =
        (Double) request.getAttribute(
            "maiorSaldoAtual"
        );

    if (maiorSaldoAtual == null) {
        maiorSaldoAtual = 0.0;
    }
%>

<h3>

    R$
    <%= String.format(
            "%.2f",
            maiorSaldoAtual
        ).replace(".", ",") %>

</h3>

<span>
    Saldo atual
</span>

				</div>


				<!-- CONTAS DIGITAIS -->

				<div class="card">

					<p>Contas Digitais</p>

					<%
    Double totalContasDigitais =
        (Double) request.getAttribute(
            "totalContasDigitais"
        );

    if (totalContasDigitais == null) {
        totalContasDigitais = 0.0;
    }
%>

<h3>

    R$
    <%= String.format(
            "%.2f",
            totalContasDigitais
        ).replace(".", ",") %>

</h3>

					<span> Conta Digital </span>

				</div>


				<!-- POUPANÇA -->

				<div class="card">

					<p>Poupança</p>

					<%
    Double totalPoupanca =
        (Double) request.getAttribute(
            "totalPoupanca"
        );

    if (totalPoupanca == null) {
        totalPoupanca = 0.0;
    }
%>

<h3>

    R$
    <%= String.format(
            "%.2f",
            totalPoupanca
        ).replace(".", ",") %>

</h3>
<span>
    Total em Poupança
</span>
</div>>

			</section>


			<!-- =================================================
         CADASTRAR CONTA
         ================================================= -->

			<section class="panel">


				<div class="panel-header">

					<h3>Cadastrar Conta Financeira</h3>

				</div>


				<form
					action="${pageContext.request.contextPath}/ContaFinanceiraController"
					method="post">

					<input type="hidden" name="action" value="adicionar">

					<div class="form-grid">

						<div class="input-group">
							<label for="nomeConta"> Nome da conta </label> <input type="text"
								id="nomeConta" name="nomeConta"
								placeholder="Ex: Conta Principal" required>
						</div>

						<div class="input-group">
							<label for="tipoConta"> Tipo da conta </label> <select
								id="tipoConta" name="tipoConta" required>

								<option value="Conta Digital">Conta Digital</option>

								<option value="Conta Corrente">Conta Corrente</option>

								<option value="Poupança">Poupança</option>

								<option value="Carteira Física">Carteira Física</option>

							</select>
						</div>

						<div class="input-group">
							<label for="saldoInicial"> Saldo inicial </label> <input
								type="number" id="saldoInicial" name="saldoInicial" step="0.01"
								value="0.00" placeholder="Ex: 1000.00" required>
						</div>

						<div class="input-group">
							<label for="banco"> Banco </label> <input type="text" id="banco"
								name="banco" placeholder="Ex: Nubank"> <small>
								Opcional. </small>
						</div>

					</div>

					<div class="form-actions">

						<button type="submit" class="btn-primary">Salvar Conta</button>

					</div>

				</form>

			</section>


			<!-- =================================================
         CONTAS CADASTRADAS
         ================================================= -->

			<section class="panel">


				<div class="panel-header">

					<h3>Contas Cadastradas</h3>

				</div>


				<div class="table-wrapper">


					<table>


						<thead>

							<tr>

								<th>Conta</th>

								<th>Tipo</th>

								<th>Banco</th>

								<th>Saldo Inicial</th>

								<th>Status</th>

								<th>Ações</th>

							</tr>

						</thead>


						<tbody>


							<%
							if (listaContas.isEmpty()) {
							%>

							<tr>

								<td colspan="6"
									style="text-align: center; color: var(--muted); padding: 20px;">

									Nenhuma conta cadastrada.</td>

							</tr>

							<%
							}

							for (ContaFinanceiraModel conta : listaContas) {
							%>


							<tr>


								<!-- CONTA -->

								<td><strong> <%=conta.getNomeConta()%>
								</strong></td>


								<!-- TIPO -->

								<td><%=conta.getTipoConta()%></td>


								<!-- BANCO -->

								<td><%=conta.getBanco() != null && !conta.getBanco().isEmpty() ? conta.getBanco() : "-"%></td>


								<!-- SALDO -->

								<td
									class="<%=conta.getSaldoInicial() < 0 ? "expense" : "income"%>">

									R$ <%=String.format("%.2f", conta.getSaldoInicial()).replace(".", ",")%>

								</td>


								<!-- STATUS -->

								<td>
									<%
									if (conta.isAtiva()) {
									%> <span class="badge green"> Ativa </span> <%
 } else {
 %> <span class="badge red"> Inativa </span> <%
 }
 %>

								</td>


								<!-- AÇÕES -->

								<td><a
									href="${pageContext.request.contextPath}/ContaFinanceiraController?action=editar&id=<%= conta.getID_ContaFinanceira() %>"
									class="btn-secondary"> Editar </a>


									<form
										action="${pageContext.request.contextPath}/ContaFinanceiraController"
										method="post" style="display: inline;">

										<input type="hidden" name="action" value="deletar"> <input
											type="hidden" name="id"
											value="<%=conta.getID_ContaFinanceira()%>">

										<button type="submit" class="btn-danger"
											onclick="return confirm('Deseja realmente excluir esta conta?');">

											Excluir</button>

									</form></td>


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
	<%
	if (erro != null || sucesso != null) {
	%>

	<div id="modalMensagem">

		<div id="modalConteudo">

			<%
			if (erro != null) {
			%>

			<div class="modalIcone modalErro">!</div>

			<h2>Não foi possível realizar a operação</h2>

			<p>
				<%=erro%>
			</p>

			<%
			} else {
			%>

			<div class="modalIcone modalSucesso">✓</div>

			<h2>Sucesso</h2>

			<p>
				<%=sucesso%>
			</p>

			<%
			}
			%>

			<button type="button" onclick="fecharModal()">OK</button>

		</div>

	</div>



	<script>
		function fecharModal() {

			const modal = document.getElementById("modalMensagem");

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
