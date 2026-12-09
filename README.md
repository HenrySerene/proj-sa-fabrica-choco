# Fábrica de Chocolate Serra — Java + MySQL

## Sobre o Projeto

Este projeto foi desenvolvido como parte de um **Trabalho de Situação de Aprendizagem (SA)**, com o objetivo de desenvolver um sistema computacional para a administração de uma fábrica de chocolate fictícia chamada **Serra**.

O sistema busca facilitar o gerenciamento dos processos da fábrica, permitindo o controle de matérias-primas, receitas, produção de lotes e inspeções de qualidade.

## Tecnologias Utilizadas

- **Java:** linguagem utilizada no desenvolvimento do sistema.
- **MySQL:** sistema de gerenciamento do banco de dados.
- **JDBC:** conexão entre a aplicação Java e o banco de dados.
- **Maven:** gerenciamento de dependências e compilação do projeto.
- **Visual Studio Code:** ambiente de desenvolvimento.

## Requisitos

- JDK 17 ou superior.
- Visual Studio Code.
- Extensões Extension Pack for Java e Maven for Java.
- MySQL Server.
- MySQL Workbench (recomendado para executar e administrar o banco de dados).

## Funcionalidades

Nesta primeira versão, o sistema disponibiliza:

- Cadastro, listagem, atualização e exclusão de matérias-primas.
- Cadastro, listagem, atualização e exclusão de receitas.
- Gerenciamento da composição das receitas.
- Registro e listagem de lotes de produção.
- Baixa automática e transacional das matérias-primas utilizadas na produção.
- Inspeção de qualidade dos lotes.
- Controle de aprovação e liberação comercial dos produtos.

## Estrutura do Projeto

- `src/main/java`: código-fonte da aplicação Java.
- `src/main/java/br/com/fabrica/config`: configuração da conexão com o banco de dados.
- `database/schema.sql`: estrutura do banco de dados.
- `pom.xml`: configuração do Maven e suas dependências.

## Instalação e Execução

1. Instale o JDK, o MySQL Server e o Visual Studio Code.
2. Execute o arquivo `database/schema.sql` no MySQL Workbench para criar a estrutura do banco de dados.
3. Configure as credenciais de acesso ao MySQL por meio das variáveis de ambiente `DB_USER` e `DB_PASSWORD`.
4. Abra a pasta do projeto no Visual Studio Code.
5. Aguarde o Maven reconhecer o projeto e baixar as dependências necessárias.
6. Execute o arquivo `Main.java` para iniciar o sistema.

## Regras Importantes do Sistema

- A porcentagem de cacau de uma receita deve estar entre 0% e 100%.
- A quantidade produzida deve ser maior que zero.
- A data de validade deve ser posterior à data de fabricação.
- Cada lote pode possuir apenas uma inspeção de qualidade.
- Um lote somente pode ser liberado comercialmente quando aprovado na inspeção.
- A produção realiza a baixa do estoque de matérias-primas conforme a composição cadastrada na receita.

## Composição das Receitas

A composição de cada receita é armazenada na tabela `receita_materia_prima`.

Ela informa a quantidade, em quilogramas, de cada matéria-prima necessária para produzir 1 kg de chocolate.

**Importante:** antes de registrar um lote de produção, é necessário cadastrar a composição da receita e garantir que exista estoque suficiente dos ingredientes.

Desenvolvido para fins acadêmicos como parte de uma Situação de Aprendizagem.