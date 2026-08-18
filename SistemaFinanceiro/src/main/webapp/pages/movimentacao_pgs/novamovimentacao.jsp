
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList"%>
<%@ page import="br.com.SaldoPlus.Model.ContaFinanceiraModel"%>
<%@ page import="br.com.SaldoPlus.Model.CategoriaModel"%>

<%
ArrayList<ContaFinanceiraModel> contas = (ArrayList<ContaFinanceiraModel>) request.getAttribute("listaContas");

ArrayList<CategoriaModel> categorias = (ArrayList<CategoriaModel>) request.getAttribute("listaCategorias");

if (contas == null) {
	contas = new ArrayList<>();
}

if (categorias == null) {
	categorias = new ArrayList<>();
}

String erro = (String) request.getAttribute("erro");
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/pages/dashboard_pgs/style.css">
<title>Nova Movimentação - Saldo+</title>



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
					href="${pageContext.request.contextPath}/TransferenciaController?action=listar"
					class="active"> Movimentações </a> <a
					href="${pageContext.request.contextPath}/ContaFinanceiraController?action=listar">
					Contas </a> <a
					href="${pageContext.request.contextPath}/CategoriaController?action=listar">
					Categorias </a> <a
					href="${pageContext.request.contextPath}/TransferenciaController?action=previsao">
					Previsão </a>

			</nav>


			<!-- PARTE INFERIOR DA SIDEBAR -->

			<div class="sidebar-bottom">


				<!-- USUÁRIO -->

				<div class="user-box">

					<div class="user-avatar">U</div>

					<div class="user-info">

						<strong> Usuário </strong> <span> Conta ativa </span> <small>
							Online </small>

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

			<div class="topbar">

				<div>

					<h2>Nova Movimentação</h2>

					<p>Cadastre uma nova entrada ou saída financeira.</p>

				</div>

				<div class="actions">

					<a
						href="<%=request.getContextPath()%>/TransferenciaController?action=listar"
						class="btn-secondary"> Voltar </a>

				</div>

			</div>


			<!-- ERRO -->

			<%
			if (erro != null) {
			%>

			<div class="scenario-box"
				style="background: #fee2e2; border-color: #fecaca; border-left-color: #dc2626;">

				<h4 style="color: #991b1b;">Erro</h4>

				<p>
					<%=erro%>
				</p>

			</div>

			<%
			}
			%>


			<!-- =================================================
             FORMULÁRIO
             ================================================= -->

			<section class="panel">

				<div class="panel-header">

					<h3>Dados da movimentação</h3>

				</div>


				<form
					action="<%=request.getContextPath()%>/TransferenciaController"
					method="post">

					<input type="hidden" name="action" value="adicionar">


					<div class="form-grid">


						<!-- CONTA -->

						<div class="input-group">

							<label for="contaFinanceiraID"> Conta financeira </label> <select
								id="contaFinanceiraID" name="contaFinanceiraID" required>

								<option value="">Selecione uma conta</option>

								<%
								for (ContaFinanceiraModel conta : contas) {
								%>

								<option value="<%=conta.getID_ContaFinanceira()%>">
									<%=conta.getNomeConta()%>
								</option>

								<%
								}
								%>

							</select>

						</div>


						<!-- CATEGORIA -->

						<div class="input-group">

							<label for="categoriaID"> Categoria </label> <select
								id="categoriaID" name="categoriaID" required disabled>

								<option value="">Selecione uma categoria</option>

								<%
								for (CategoriaModel categoria : categorias) {
								%>

								<option value="<%=categoria.getID_Categoria()%>"
									data-tipo="<%=categoria.getTipoCategoria()%>">

									<%=categoria.getNomeCategoria()%>

								</option>

								<%
								}
								%>

							</select>

						</div>


						<!-- TIPO -->

						<div class="input-group">

							<label for="tipoTransferencia"> Tipo </label> <select
								id="tipoTransferencia" name="tipoTransferencia" required>

								<option value="">Selecione</option>

								<option value="Entrada">Entrada</option>

								<option value="Saida">Saída</option>

							</select>

						</div>


						<!-- STATUS -->

						<div class="input-group">

							<label for="statusTransferencia"> Status </label> <select
								id="statusTransferencia" name="statusTransferencia" required>

								<option value="Na Conta">Na Conta</option>

								<option value="Previsto">Previsto</option>

							</select> <small id="statusAjuda"> Apenas o dias anteriores ou o
								atual </small>

						</div>


						<!-- VALOR -->

						<div class="input-group">

							<label for="valorTransferencia"> Valor </label> <input
								type="number" id="valorTransferencia" name="valorTransferencia"
								step="0.01" min="0" placeholder="0,00" required>

						</div>


						<!-- DATA -->

						<div class="input-group">

							<label for="dataTransferencia"> Data </label> <input type="date"
								id="dataTransferencia" name="dataTransferencia" required>

							<small id="dataAjuda"> Movimentação já realizada. </small>

						</div>


						<!-- RECORRENTE -->

						<div class="input-group">

							<label for="recorrente"> Movimentação recorrente? </label> <select
								id="recorrente" name="recorrente"
								onchange="mostrarRecorrencia()" required>

								<option value="false">Não</option>

								<option value="true">Sim</option>

							</select>

						</div>


						<!-- DESCRIÇÃO -->

						<div class="input-group">

							<label for="descTransferencia"> Descrição </label> <input
								type="text" id="descTransferencia" name="descTransferencia"
								placeholder="Ex.: Conta de energia">

						</div>


						<!-- =================================================
                         ÁREA DE RECORRÊNCIA
                         ================================================= -->

						<div class="input-group full" id="areaRecorrencia"
							style="display: none;">

							<div class="scenario-box">

								<h4>Configuração da recorrência</h4>

								<p>Informe como essa movimentação deverá se repetir.</p>


								<div class="form-grid" style="margin-top: 10px;">

									<!-- TIPO DE RECORRÊNCIA -->

									<div class="input-group">

										<label for="tipoRecorrencia"> Tipo de recorrência </label> <select
											id="tipoRecorrencia" name="tipoRecorrencia"
											onchange="alterarTipoRecorrencia()">

											<option value="">Selecione</option>

											<option value="fixo">Fixo</option>

											<option value="dataFim">Até uma data</option>

											<option value="repeticoes">Número de repetições</option>

										</select>

									</div>


									<!-- FREQUÊNCIA -->

									<div class="input-group">

										<label for="frequencia"> Frequência </label> <select
											id="frequencia" name="frequencia">

											<option value="">Selecione</option>

											<option value="Diaria">Diária</option>

											<option value="Semanal">Semanal</option>

											<option value="Mensal">Mensal</option>

											<option value="Anual">Anual</option>

										</select>

									</div>


									<!-- DATA INÍCIO -->



									<!-- DATA DE FIM -->

									<div class="input-group">

										<label for="dataFim"> Data de fim </label> <input type="date"
											id="dataFim" name="dataFim" disabled>

									</div>


									<!-- REPETIÇÕES -->

									<div class="input-group">

										<label for="repeticoes"> Repetições </label> <input
											type="number" id="repeticoes" name="repeticoes" min="1"
											disabled> <small id="ajudaRepeticoes">
											Selecione quantas vezes a movimentação será repetida. </small>

									</div>

								</div>

							</div>

						</div>


						<!-- RECORRÊNCIA ID -->

						<input type="hidden" name="recorrenciaID" value="">


						<!-- BOTÕES -->

						<div class="input-group full">

							<div class="form-actions">

								<a
									href="<%=request.getContextPath()%>/TransferenciaController?action=listar"
									class="btn-secondary"> Cancelar </a>

								<button type="submit" class="btn-primary">Salvar
									movimentação</button>

							</div>

						</div>

					</div>

				</form>

			</section>

		</main>

	</div>


	<!-- =========================================================
     JAVASCRIPT
     ========================================================= -->

	<script>
		const statusTransferencia = document
				.getElementById("statusTransferencia");

		const dataTransferencia = document.getElementById("dataTransferencia");

		const statusAjuda = document.getElementById("statusAjuda");

		const dataAjuda = document.getElementById("dataAjuda");

		const dataFim = document.getElementById("dataFim");

		const repeticoes = document.getElementById("repeticoes");

		const dataFimAjuda = document.getElementById("dataFimAjuda");

		const repeticoesAjuda = document.getElementById("repeticoesAjuda");

		function formatarDataHoje() {

			const hoje = new Date();

			const ano = hoje.getFullYear();

			const mes = String(hoje.getMonth() + 1).padStart(2, "0");

			const dia = String(hoje.getDate()).padStart(2, "0");

			return `${ano}-${mes}-${dia}`;
		}

		function atualizarLimiteRecorrencia() {

			/*
			 * =====================================================
			 * DATA DE FIM PREENCHIDA
			 * =====================================================
			 */

			if (dataFim.value !== "") {

				repeticoes.disabled = true;
				repeticoes.value = "";

				dataFimAjuda.textContent = "A recorrência será encerrada nesta data.";

				repeticoesAjuda.textContent = "Bloqueado porque foi definida uma data de fim.";

				return;
			}

			/*
			 * =====================================================
			 * REPETIÇÕES PREENCHIDAS
			 * =====================================================
			 */

			if (repeticoes.value !== "") {

				dataFim.disabled = true;
				dataFim.value = "";

				repeticoesAjuda.textContent = "A recorrência será encerrada após "
						+ repeticoes.value + " ocorrência(s).";

				dataFimAjuda.textContent = "Bloqueado porque foi definido um número de repetições.";

				return;
			}

			/*
			 * =====================================================
			 * NENHUM DOS DOIS PREENCHIDO
			 * =====================================================
			 */

			dataFim.disabled = false;
			repeticoes.disabled = false;

			dataFimAjuda.textContent = "Escolha uma data para encerrar a recorrência.";

			repeticoesAjuda.textContent = "Escolha quantas vezes a movimentação será repetida.";
		}

		function atualizarRegraData() {

			const hoje = formatarDataHoje();

			if (statusTransferencia.value === "Na Conta") {

				/*
				 * Na Conta:
				 * hoje ou qualquer data anterior.
				 */

				dataTransferencia.max = hoje;

				statusAjuda.textContent = "Valido apenas o dia atual ou anteriores";

				dataAjuda.textContent = "A movimentação já aconteceu.";

			} else if (statusTransferencia.value === "Previsto") {

				/*
				 * Previsto:
				 * somente datas futuras.
				 */

				const dataMinima = new Date();

				dataMinima.setDate(dataMinima.getDate() + 1);

				const ano = dataMinima.getFullYear();

				const mes = String(dataMinima.getMonth() + 1).padStart(2, "0");

				const dia = String(dataMinima.getDate()).padStart(2, "0");

				dataTransferencia.min = `${ano}-${mes}-${dia}`;

				dataTransferencia.removeAttribute("max");

				statusAjuda.textContent = "Somente para uma data futura.";

				dataAjuda.textContent = "A movimentação ainda acontecerá.";

			}

			dataFim.addEventListener("input", atualizarLimiteRecorrencia);

			repeticoes.addEventListener("input", atualizarLimiteRecorrencia);
		}

		function mostrarRecorrencia() {

			const recorrente = document.getElementById("recorrente").value;

			const area = document.getElementById("areaRecorrencia");

			const tipoRecorrencia = document.getElementById("tipoRecorrencia");

			const frequencia = document.getElementById("frequencia");

			const dataFim = document.getElementById("dataFim");

			const repeticoes = document.getElementById("repeticoes");

			if (recorrente === "true") {

				area.style.display = "block";

				tipoRecorrencia.required = true;
				frequencia.required = true;

				alterarTipoRecorrencia();

			} else {

				area.style.display = "none";

				tipoRecorrencia.required = false;
				frequencia.required = false;

				tipoRecorrencia.value = "";

				frequencia.value = "";

				dataFim.value = "";
				repeticoes.value = "";

				dataFim.disabled = true;
				repeticoes.disabled = true;

				dataFim.required = false;
				repeticoes.required = false;
			}
		}

		function alterarTipoRecorrencia() {

			const tipo = document.getElementById("tipoRecorrencia").value;

			const dataFim = document.getElementById("dataFim");

			const repeticoes = document.getElementById("repeticoes");

			/*
			 * =====================================================
			 * FIXO
			 * =====================================================
			 */

			if (tipo === "fixo") {

				dataFim.value = "";
				repeticoes.value = "";

				dataFim.disabled = true;
				repeticoes.disabled = true;

				dataFim.required = false;
				repeticoes.required = false;
			}

			/*
			 * =====================================================
			 * ATÉ UMA DATA
			 * =====================================================
			 */

			else if (tipo === "dataFim") {

				repeticoes.value = "";

				dataFim.disabled = false;
				repeticoes.disabled = true;

				dataFim.required = true;
				repeticoes.required = false;
			}

			/*
			 * =====================================================
			 * NÚMERO DE REPETIÇÕES
			 * =====================================================
			 */

			else if (tipo === "repeticoes") {

				dataFim.value = "";

				dataFim.disabled = true;
				repeticoes.disabled = false;

				dataFim.required = false;
				repeticoes.required = true;
			}

			/*
			 * =====================================================
			 * NENHUM
			 * =====================================================
			 */

			else {

				dataFim.value = "";
				repeticoes.value = "";

				dataFim.disabled = true;
				repeticoes.disabled = true;

				dataFim.required = false;
				repeticoes.required = false;
			}
		}

		/*
		 * Quando o status muda,
		 * atualiza imediatamente a regra da data.
		 */

		statusTransferencia.addEventListener("change", function() {

			atualizarRegraData();

			/*
			 * Atualiza também a data inicial
			 * da recorrência, se ela estiver aberta.
			 */

			if (document.getElementById("recorrente").value === "true") {
				mostrarRecorrencia();
			}
		});

		/*
		 * Validação extra antes do envio.
		 *
		 * O Controller também valida.
		 * Isso aqui serve apenas para dar
		 * resposta imediata ao usuário.
		 */

		document.querySelector("form").addEventListener(
				"submit",
				function(event) {

					const status = statusTransferencia.value;

					const data = dataTransferencia.value;

					/*
					 * Não continua se não houver data.
					 */

					if (!data) {

						event.preventDefault();

						alert("Informe a data da movimentação.");

						return;
					}

					/*
					 * =====================================================
					 * DATA DE HOJE SEM PROBLEMAS DE TIMEZONE
					 * =====================================================
					 */

					const agora = new Date();

					const ano = agora.getFullYear();

					const mes = String(agora.getMonth() + 1).padStart(2, "0");

					const dia = String(agora.getDate()).padStart(2, "0");

					const hoje = ano + "-" + mes + "-" + dia;

					/*
					 * =====================================================
					 * NA CONTA
					 *
					 * Hoje ou passado.
					 * =====================================================
					 */

					if (status === "Na Conta" && data > hoje) {

						event.preventDefault();

						alert("Movimentações 'Na Conta' "
								+ "devem possuir a data de hoje "
								+ "ou uma data anterior.");

						return;
					}

					/*
					 * =====================================================
					 * PREVISTO
					 *
					 * Somente futuro.
					 * =====================================================
					 */

					if (status === "Previsto" && data <= hoje) {

						event.preventDefault();

						alert("Movimentações 'Previsto' "
								+ "devem possuir uma data futura.");

						return;
					}

				});

		/*
		 * Inicializa a tela.
		 */

		atualizarRegraData();
	</script>

	<script>
		const tipoTransferencia = document.getElementById("tipoTransferencia");

		const categoriaID = document.getElementById("categoriaID");

		function normalizarTipo(texto) {

			return texto.normalize("NFD").replace(/[\u0300-\u036f]/g, "")
					.trim().toLowerCase();
		}

		function atualizarCategorias() {

			const tipoSelecionado = normalizarTipo(tipoTransferencia.value);

			const opcoes = categoriaID.querySelectorAll("option");

			categoriaID.value = "";

			if (!tipoSelecionado) {

				categoriaID.disabled = true;

				opcoes.forEach(function(opcao) {

					if (opcao.value !== "") {
						opcao.hidden = true;
					}
				});

				return;
			}

			categoriaID.disabled = false;

			opcoes.forEach(function(opcao) {

				if (opcao.value === "") {
					opcao.hidden = false;
					return;
				}

				const tipoCategoria = normalizarTipo(opcao.dataset.tipo || "");

				opcao.hidden = tipoCategoria !== tipoSelecionado;
			});
		}

		tipoTransferencia.addEventListener("change", atualizarCategorias);

		atualizarCategorias();
	</script>

</body>

</html>