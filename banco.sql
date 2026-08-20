CREATE DATABASE IF NOT EXISTS SaldoPlus;

USE SaldoPlus;


-- =========================================
-- TABELA: USUARIO
-- =========================================

CREATE TABLE usuario (
    CPF VARCHAR(14) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    senha VARCHAR(255) NOT NULL,

    PRIMARY KEY (CPF),

    UNIQUE (email)
);


-- =========================================
-- TABELA: CATEGORIA
-- =========================================

CREATE TABLE categoria (
    ID_Categoria INT NOT NULL AUTO_INCREMENT,
    usuario_CPF VARCHAR(14) NOT NULL,
    tipo_categoria VARCHAR(50) NOT NULL,
    nome_categoria VARCHAR(100) NOT NULL,
    desc_categoria VARCHAR(255),

    PRIMARY KEY (ID_Categoria),

    CONSTRAINT fk_categoria_usuario
        FOREIGN KEY (usuario_CPF)
        REFERENCES usuario(CPF)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);


-- =========================================
-- TABELA: CONTA FINANCEIRA
-- =========================================

CREATE TABLE conta_financeira (
    id_conta_financeira INT NOT NULL AUTO_INCREMENT,
    usuario_CPF VARCHAR(14) NOT NULL,
    nome_conta VARCHAR(100) NOT NULL,
    tipo_conta VARCHAR(50) NOT NULL,
    saldo_inicial DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    banco VARCHAR(100),
    ativa BOOLEAN NOT NULL DEFAULT TRUE,

    PRIMARY KEY (id_conta_financeira),

    CONSTRAINT fk_conta_usuario
        FOREIGN KEY (usuario_CPF)
        REFERENCES usuario(CPF)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);


-- =========================================
-- TABELA: RECORRENCIA
-- =========================================

CREATE TABLE recorrencia (
    id_recorrencia INT NOT NULL AUTO_INCREMENT,
    frequencia VARCHAR(50) NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE NULL,
    repeticoes INT NOT NULL DEFAULT 0,
    valor_atual DECIMAL(15,2) NOT NULL DEFAULT 0.00,

    PRIMARY KEY (id_recorrencia)
);


-- =========================================
-- TABELA: TRANSFERENCIA
-- =========================================

	CREATE TABLE transferencia (
		id_transferencia INT NOT NULL AUTO_INCREMENT,

		conta_financeira_id INT NOT NULL,
		categoria_id INT NOT NULL,
		recorrencia_id INT NULL,

		tipo_transferencia VARCHAR(20) NOT NULL,
		status_transferencia VARCHAR(30) NOT NULL,
		valor_transferencia DECIMAL(15,2) NOT NULL,
		data_transferencia DATE NOT NULL,

		recorrente BOOLEAN NOT NULL DEFAULT FALSE,

		desc_transferencia VARCHAR(255),

		PRIMARY KEY (id_transferencia),

		CONSTRAINT fk_transferencia_conta
			FOREIGN KEY (conta_financeira_id)
			REFERENCES conta_financeira(id_conta_financeira)
			ON UPDATE CASCADE
			ON DELETE CASCADE,

		CONSTRAINT fk_transferencia_categoria
			FOREIGN KEY (categoria_id)
			REFERENCES categoria(id_categoria)
			ON UPDATE CASCADE
			ON DELETE RESTRICT,

		CONSTRAINT fk_transferencia_recorrencia
			FOREIGN KEY (recorrencia_id)
			REFERENCES recorrencia(id_recorrencia)
			ON UPDATE CASCADE
			ON DELETE SET NULL
	);
