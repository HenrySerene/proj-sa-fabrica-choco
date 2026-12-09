CREATE DATABASE IF NOT EXISTS fabrica_chocolate CHARACTER SET utf8mb4;
USE fabrica_chocolate;
CREATE TABLE materia_prima (
 id_materia INT AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(100) NOT NULL UNIQUE,
 quantidade_estoque_kg DECIMAL(12,3) NOT NULL DEFAULT 0,
 CHECK (quantidade_estoque_kg >= 0)
);
CREATE TABLE receita (
 id_receita INT AUTO_INCREMENT PRIMARY KEY,
 nome_chocolate VARCHAR(100) NOT NULL,
 porcentagem_cacau DECIMAL(5,2) NOT NULL,
 CHECK (porcentagem_cacau BETWEEN 0 AND 100)
);
CREATE TABLE receita_materia_prima (
 id_receita INT NOT NULL,
 id_materia INT NOT NULL,
 quantidade_kg_por_kg DECIMAL(12,5) NOT NULL,
 PRIMARY KEY(id_receita,id_materia),
 CHECK(quantidade_kg_por_kg > 0),
 FOREIGN KEY(id_receita) REFERENCES receita(id_receita),
 FOREIGN KEY(id_materia) REFERENCES materia_prima(id_materia)
);
CREATE TABLE lote_producao (
 id_lote INT AUTO_INCREMENT PRIMARY KEY,
 id_receita INT NOT NULL,
 data_fabricacao DATE NOT NULL,
 quantidade_produzida_kg DECIMAL(12,3) NOT NULL,
 validade DATE NOT NULL,
 status_comercial VARCHAR(20) NOT NULL DEFAULT 'AGUARDANDO',
 CHECK(quantidade_produzida_kg > 0),
 CHECK(validade > data_fabricacao),
 FOREIGN KEY(id_receita) REFERENCES receita(id_receita)
);
CREATE TABLE controle_qualidade (
 id_inspecao INT AUTO_INCREMENT PRIMARY KEY,
 id_lote INT NOT NULL UNIQUE,
 data_inspecao DATE NOT NULL,
 aprovado BOOLEAN NOT NULL,
 observacao VARCHAR(450),
 FOREIGN KEY(id_lote) REFERENCES lote_producao(id_lote)
);
INSERT INTO materia_prima(nome,quantidade_estoque_kg) VALUES
('Cacau',100),('Leite em pó',80),('Açúcar',120);
