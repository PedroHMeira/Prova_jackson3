-- script de criação do banco

CREATE DATABASE IF NOT EXISTS campeonato;
USE campeonato;

CREATE TABLE IF NOT EXISTS robo (
    codigo   INT         NOT NULL,
    nome     VARCHAR(50) NOT NULL,
    tipo     VARCHAR(11) NOT NULL,
    ataque   INT         NOT NULL,
    defesa   INT         NOT NULL,
    energia  INT         NOT NULL DEFAULT 100,
    vitorias INT         NOT NULL DEFAULT 0,
    derrotas INT         NOT NULL DEFAULT 0,
    empates  INT         NOT NULL DEFAULT 0,
    pontos   INT         NOT NULL DEFAULT 0,

    CONSTRAINT pk_robo PRIMARY KEY (codigo),

    CONSTRAINT ck_robo_codigo   CHECK (codigo > 0),
    CONSTRAINT ck_robo_nome     CHECK (TRIM(nome) <> ''),
    CONSTRAINT ck_robo_tipo     CHECK (tipo IN ('OFENSIVO', 'DEFENSIVO', 'EQUILIBRADO')),
    CONSTRAINT ck_robo_ataque   CHECK (ataque BETWEEN 10 AND 30),
    CONSTRAINT ck_robo_defesa   CHECK (defesa BETWEEN 0 AND 20),
    CONSTRAINT ck_robo_energia  CHECK (energia BETWEEN 0 AND 100),
    CONSTRAINT ck_robo_vitorias CHECK (vitorias >= 0),
    CONSTRAINT ck_robo_derrotas CHECK (derrotas >= 0),
    CONSTRAINT ck_robo_empates  CHECK (empates >= 0),
    CONSTRAINT ck_robo_pontos   CHECK (pontos >= 0)
);
