DROP ALL OBJECTS;

CREATE TABLE IF NOT EXISTS cal_cadastro (
	seq_cal_cadastro serial NOT NULL PRIMARY KEY,
	num_ano numeric(4) NOT NULL,
	num_situacao numeric(1) NOT NULL DEFAULT 1,
	dat_registro date NOT NULL DEFAULT CURRENT_DATE,
	num_mes numeric(2) NOT NULL,
	num_dia numeric(2) NOT NULL
);

INSERT INTO cal_cadastro (num_ano, num_mes, num_dia) VALUES (2023, 5, 14);
INSERT INTO cal_cadastro (num_ano, num_mes, num_dia) VALUES (2023, 5, 15);
INSERT INTO cal_cadastro (num_ano, num_mes, num_dia) VALUES (2023, 5, 16);

CREATE TABLE IF NOT EXISTS origem_cadastro(
    cod_origem_cadastro serial NOT NULL PRIMARY KEY,
    dsc_origem_cadastro varchar(20) NOT NULL,
    num_interessado numeric(1) NOT NULL DEFAULT 1
);

INSERT INTO origem_cadastro(dsc_origem_cadastro, num_interessado)
VALUES('Acesso Gov.Br', 1);
INSERT INTO origem_cadastro(dsc_origem_cadastro, num_interessado)
VALUES('Auto-cadastro', 2);
INSERT INTO origem_cadastro(dsc_origem_cadastro, num_interessado)
VALUES('Jucentins', 1);
INSERT INTO origem_cadastro(dsc_origem_cadastro, num_interessado)
VALUES('Cadastro Manual', 1);
INSERT INTO origem_cadastro(dsc_origem_cadastro, num_interessado)
VALUES('SIAT', 1);

CREATE TABLE IF NOT EXISTS cadastro(
    seq_cadastro SERIAL NOT NULL,
    dsc_cpfcnpj Character varying(14) NOT NULL,
    num_tipo_pessoa Numeric(1,0) NOT NULL,
    id_pruc Character  varying(60),
    seq_calendario Integer NOT NULL,
    dsc_nome_cadastro Character varying(200),
    cod_origem_cadastro Numeric(1,0),
    num_teste Numeric(1,0) NOT NULL,
    PRIMARY KEY (seq_cadastro)
    );

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, id_pruc, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('64155453000170', 1, 'ABCD1234', 123, 'Fulano de Tal', 1, 0);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('12345678910', 1, 1, 'João da Silva', 1, 0);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, id_pruc, seq_calendario, dsc_nome_cadastro,cod_origem_cadastro, num_teste)
VALUES ('12345678000101', 2, 'PRUC123', 1, 'Empresa X',1, 0);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('98765432110', 1, 2, 'Maria Oliveira', 2, 1);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('11122233344', 1, 3, 'José Santos', 2, 1);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, id_pruc, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('98765432000121', 2, 'PRUC456', 4, 'Empresa Y', 2, 1);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, id_pruc, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('37415700000157', 2, 'PRUC456', 4, 'Empresa Y', 2, 0);

INSERT INTO cadastro (dsc_cpfcnpj, num_tipo_pessoa, id_pruc, seq_calendario, dsc_nome_cadastro, cod_origem_cadastro, num_teste)
VALUES ('11822006000160', 2, 'PRUC456', 4, 'Empresa Y', 2, 0);