<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Saldo+ | Recuperar senha</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/pages/usuario_pgs/auth.css">

</head>

<body>


	<!-- =========================================================
     PÁGINA DE RECUPERAÇÃO DE SENHA
========================================================= -->

	<div class="auth-container">


		<!-- =========================================================
		     LADO ESQUERDO
		========================================================= -->

		<section class="auth-info">

			<div class="logo">

				<h1>
					Saldo<span>+</span>
				</h1>

				<p>Controle seu presente. Planeje seu futuro.</p>

			</div>


			<div class="info-content">

				<h2>Recupere o acesso à sua conta</h2>

				<p>
					Informe o e-mail cadastrado para iniciar o processo de
					recuperação da sua senha.
				</p>

			</div>

		</section>


		<!-- =========================================================
		     LADO DIREITO
		========================================================= -->

		<section class="auth-box">

			<div class="form-card">


				<h2>Recuperar senha</h2>

				<p class="subtitle">
					Informe o e-mail cadastrado na sua conta.
				</p>


				<!-- FORMULÁRIO -->

				<form action="#" method="post">


					<div class="input-group">

						<label for="email">

							E-mail

						</label>

						<input type="email"
							id="email"
							name="email"
							placeholder="Digite seu e-mail"
							required>

					</div>


					<button type="submit" class="btn-primary">

						Enviar link de recuperação

					</button>

				</form>


				<p class="redirect">

					Lembrou sua senha?

					<a
						href="${pageContext.request.contextPath}/pages/usuario_pgs/acesso.jsp">

						Voltar para o login

					</a>

				</p>


			</div>

		</section>

	</div>

</body>

</html>