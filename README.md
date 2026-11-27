# EstoquePro: Controle de Estoque Web

Aplicação web para controle de estoque de produtos, desenvolvida com **Java**, **Spring Boot**, **Spring Data JPA**, **MySQL** e **Thymeleaf**. Projeto baseado na aplicação de Controle de Estoque do SENAI.

## Funcionalidades

- Cadastro, edição e exclusão de produtos
- Categorias de produtos, com filtro por categoria
- Pesquisa de produtos por nome
- Filtro de produtos com estoque baixo
- Indicadores gerais: total de produtos, total de unidades, valor total do estoque, produtos com estoque baixo e número de categorias
- Adição e retirada de unidades diretamente na listagem
- Destaque visual para produtos com menos de 5 unidades
- Persistência dos dados em MySQL

## Tecnologias

| Camada         | Tecnologia                      |
|----------------|---------------------------------|
| Linguagem      | Java 17                         |
| Framework      | Spring Boot 3.4.2               |
| Web / Views    | Spring MVC + Thymeleaf          |
| Persistência   | Spring Data JPA (Hibernate)     |
| Banco de dados | MySQL                           |
| Build          | Maven                           |

## Estrutura do projeto

```
src/main/java/br/com/senai/estoque/
├── EstoqueApplication.java          # Classe principal
├── controller/ProdutoController.java # Rotas e regras de tela
├── model/Produto.java                # Entidade Produto
└── repository/ProdutoRepository.java # Acesso ao banco (JPA)

src/main/resources/
├── application.properties            # Configuração do banco e da aplicação
├── schema.sql                        # Criação do banco estoque_senai
├── templates/
│   ├── index.html                    # Listagem, filtros e cadastro
│   └── editar.html                   # Tela de edição
└── static/css/estilo.css             # Estilos
```

## Pré-requisitos

- JDK 17 ou superior
- Maven (ou a IDE com suporte a Maven, como IntelliJ IDEA)
- MySQL 8 ou superior

## Como executar

1. Crie o banco de dados no MySQL:

   ```sql
   CREATE DATABASE estoque_senai;
   ```

   Você também pode executar o arquivo `src/main/resources/schema.sql`.

2. Abra `src/main/resources/application.properties` e informe a senha do seu usuário MySQL:

   ```properties
   spring.datasource.username=root
   spring.datasource.password=sua_senha_aqui
   ```

3. Execute a aplicação. Pelo terminal:

   ```bash
   mvn spring-boot:run
   ```

   Ou abra o projeto como projeto Maven na sua IDE e execute `EstoqueApplication.java`.

4. Acesse no navegador:

   ```
   http://localhost:8080
   ```

As tabelas são criadas automaticamente pelo Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

> **Observação:** a URL de conexão inclui `allowPublicKeyRetrieval=true` para evitar o erro `Public Key Retrieval is not allowed` em versões recentes do MySQL.

## Rotas principais

| Método | Rota                | Descrição                                   |
|--------|---------------------|---------------------------------------------|
| GET    | `/`                 | Lista produtos, com filtros e indicadores   |
| POST   | `/salvar`           | Cadastra um novo produto                    |
| GET    | `/editar/{id}`      | Abre a tela de edição de um produto         |
| POST   | `/atualizar`        | Salva as alterações de um produto           |
| GET    | `/adicionar/{id}`   | Adiciona 1 unidade ao estoque               |
| GET    | `/remover/{id}`     | Remove 1 unidade do estoque                 |
| GET    | `/excluir/{id}`     | Exclui um produto                           |

Os filtros da listagem são enviados como parâmetros na URL: `nome`, `categoria` e `baixo=true`.

## Modelo de dados

A entidade `Produto` é mapeada para a tabela `produtos`:

| Campo       | Tipo    | Regras                          |
|-------------|---------|---------------------------------|
| `id`        | Long    | Chave primária, autoincremento  |
| `nome`      | String  | Obrigatório, até 100 caracteres |
| `preco`     | double  | Obrigatório, não negativo       |
| `quantidade`| int     | Obrigatório, não negativo       |
| `categoria` | String  | Opcional                        |

## Licença

Projeto educacional. Defina a licença desejada antes de publicar.
