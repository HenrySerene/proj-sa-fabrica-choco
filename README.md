# Fábrica de Chocolate — Java + MySQL

## Requisitos
JDK 17+, VS Code, extensões Extension Pack for Java e Maven for Java, MySQL Server.

## Instalação
1. Execute `database/schema.sql` no MySQL Workbench.
2. Edite `src/main/java/br/com/fabrica/config/Conexao.java` e informe usuário/senha do MySQL.
3. Abra esta pasta no VS Code, aguarde o Maven baixar o driver e execute `Main.java`.

## Funcionalidades desta primeira versão
CRUD de matérias-primas e receitas; composição de receita; registro de lote com baixa transacional dos ingredientes; inspeção única por lote; liberação comercial somente se aprovado.

A composição informa quantos kg de cada ingrediente são usados para produzir 1 kg de chocolate. Cadastre a composição em `receita_materia_prima` antes de registrar lotes.
