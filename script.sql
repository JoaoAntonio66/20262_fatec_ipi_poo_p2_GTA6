CREATE DATABASE IF NOT EXISTS db_gta;
USE db_gta;

CREATE TABLE IF NOT EXISTS tb_partida (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    jogador VARCHAR(200),
    pontuacao INT
);