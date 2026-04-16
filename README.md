# API RESTful de HelpDesk

> **Nota:** Este projeto foi desenvolvido como parte da avaliação da disciplina de **Desenvolvimento de Software em Nuvem** no curso de Análise e Desenvolvimento de Sistemas. O objetivo foi aplicar conceitos de desenvolvimento de APIs seguras, escaláveis e prontas para a nuvem.

Esta é uma API RESTful desenvolvida em Java com Spring Boot para um sistema de HelpDesk. O projeto serve como backend para gerenciar chamados de suporte técnico, usuários e autenticação, seguindo as melhores práticas de desenvolvimento de software em nuvem.

## Tecnologias Utilizadas

*   **Java 17**
*   **Spring Boot 3.2.5**
*   **Maven**
*   Spring Data JPA
*   Spring Security
*   Spring Web
*   **PostgreSQL** (para produção)
*   **H2 Database** (para desenvolvimento)
*   **JSON Web Tokens (JWT)** para autenticação
*   Lombok
*   **Springdoc OpenAPI (Swagger)** para documentação da API

## Funcionalidades

*   Autenticação de usuários baseada em JWT.
*   Gerenciamento de Usuários (CRUD) com diferentes perfis (ADMIN, USUARIO).
*   Gerenciamento de Chamados (CRUD) com status, prioridade e associação a técnicos e solicitantes.
*   Sistema de Comentários nos chamados.
*   Controle de acesso baseado em perfis (Role-Based Access Control).
*   Documentação da API interativa com Swagger.
*   Configuração separada para ambientes de desenvolvimento e produção usando Spring Profiles.

## Endpoints da API

A documentação completa e interativa da API está disponível via Swagger UI.
Após iniciar a aplicação, acesse: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

### Principais Endpoints:

*   **Autenticação**
    *   `POST /login`: Autentica um usuário e retorna um token JWT.
*   **Usuários**
    *   `POST /usuarios`: Cria um novo usuário (endpoint aberto).
    *   `GET /usuarios`: Lista todos os usuários (somente ADMIN).
    *   `GET /usuarios/{id}`: Busca um usuário por ID.
*   **Chamados**
    *   `POST /chamados`: Cria um novo chamado.
    *   `GET /chamados`: Lista os chamados do usuário logado (ou todos, se for ADMIN).
    *   `GET /chamados/{id}`: Busca um chamado por ID.
    *   `PUT /chamados/{id}`: Atualiza um chamado.
    *   `DELETE /chamados/{id}`: Deleta um chamado (somente ADMIN).
    *   `GET /chamados/{id}/comentarios`: Lista os comentários de um chamado.
    *   `POST /chamados/{id}/comentarios`: Adiciona um comentário a um chamado.

## Configuração e Execução

### Pré-requisitos

*   JDK 17 ou superior
*   Apache Maven

### Como Executar

1.  Clone o repositório:
    ```sh
    git clone <url-do-repositorio>
    ```
2.  Navegue até a pasta do projeto:
    ```sh
    cd helpdesk-api
    ```
3.  Execute a aplicação com o Maven:
    ```sh
    mvn spring-boot:run
    ```

A aplicação iniciará por padrão com o perfil `dev`, utilizando um banco de dados em memória (H2).
O console do H2 pode ser acessado em: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
*   **URL JDBC**: `jdbc:h2:mem:helpdesk`

## Variáveis de Ambiente para Produção

Para executar a aplicação em um ambiente de produção (perfil `cloud`), é **obrigatório** configurar as seguintes variáveis de ambiente. **Nunca armazene esses valores diretamente no código-fonte.**

*   `DB_URL`: A URL de conexão com o banco de dados PostgreSQL.
*   `DB_USERNAME`: O nome de usuário do banco de dados.
*   `DB_PASSWORD`: A senha do banco de dados.
*   `JWT_SECRET`: Uma chave secreta longa e aleatória para assinar os tokens JWT.
*   `JWT_EXPIRATION_MS`: O tempo de expiração do token em milissegundos (padrão: `86400000` - 24 horas).

Para ativar o perfil de produção, inicie a aplicação com o seguinte argumento:
```sh
mvn spring-boot:run -Dspring-boot.run.profiles=cloud
```

## Estrutura do Projeto

```
src
├── main
│   ├── java/com/example/api_restful
│   │   ├── config       # Configurações (OpenAPI, Inicialização de dados)
│   │   ├── controller   # Controladores REST
│   │   ├── dto          # Data Transfer Objects
│   │   ├── exception    # Tratamento de exceções globais
│   │   ├── model        # Entidades JPA e Enums
│   │   ├── repository   # Repositórios Spring Data JPA
│   │   ├── security     # Configuração de segurança e JWT
│   │   └── service      # Lógica de negócio
│   └── resources
│       ├── application.properties          # Configuração principal
│       ├── application-dev.properties    # Configs para ambiente de dev
│       └── application-cloud.properties  # Configs para ambiente de produção
└── test
```
