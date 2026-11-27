# EstoquePro — Controle de Estoque Web

Projeto baseado na aplicação de Controle de Estoque do SENAI, desenvolvido com Java, Spring Boot, Spring Data JPA, MySQL e Thymeleaf.

## Funcionalidades
- Cadastro de produtos
- Categorias
- Pesquisa por nome
- Filtro por categoria
- Filtro de estoque baixo
- Indicadores de produtos, unidades e valor total
- Adição e retirada de unidades
- Edição de produtos
- Exclusão de produtos
- Destaque visual para estoque abaixo de 5 unidades
- Persistência em MySQL

## Como executar
1. Crie o banco `estoque_senai` no MySQL.
2. Abra `src/main/resources/application.properties` e informe a senha do usuário `root`.
3. Abra o projeto no IntelliJ IDEA como projeto Maven.
4. Execute `EstoqueApplication.java`.
5. Acesse `http://localhost:8080`.

A URL do MySQL inclui `allowPublicKeyRetrieval=true` para evitar o erro de conexão `Public Key Retrieval is not allowed`.
