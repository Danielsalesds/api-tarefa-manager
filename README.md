API Restful - Projeto com Spring Boot

Descrição:
Este projeto consiste em uma API Restful desenvolvida em Java utilizando o Spring Boot, Spring Data JPA e PostgreSQL.
O banco de dados é configurado via Docker Compose, garantindo praticidade na inicialização e padronização do ambiente.

O desenvolvimento foi realizado utilizando o IntelliJ IDEA como IDE.
Funcionalidades Implementadas

1- Criação de uma API Restful utilizando Spring Boot

2- Integração com PostgreSQL através do Spring Data JPA

3- Configuração do banco de dados com Docker Compose

4- Documentação básica para execução em ambiente local

Pré-requisitos:

Antes de rodar o projeto, certifique-se de ter instalado em sua máquina:

Docker e Docker Compose,
Java 17+,
Maven

Como executar o projeto:

1- Subir o banco de dados com Docker Compose
 -- Dentro da raiz do projeto, execute: docker-compose up -d
 --Isso criará e iniciará o container do PostgreSQL com as configurações definidas no arquivo docker-compose.yml. 

2- Rodar a aplicação Spring Boot

Você pode rodar de duas formas
Pelo IntelliJ IDEA:
 -- Basta clicar no botão Run para iniciar a aplicação.
Pelo terminal:
Na raiz do projeto, execute: mvn spring-boot:run

3- Acessar a API

Após a aplicação estar rodando, a API estará disponível em: http://localhost:8080 padrão.
ou na porta http://localhost:8082 que foi a definida em configuração.

Endpoints da API:

POST /tarefa/cadastrar → Cadastrar nova tarefa

PUT /tarefa/{id} → Atualizar tarefa

PUT /tarefa/{id}/concluir → Concluir tarefa

DELETE /tarefa/{id} → Excluir (soft delete) tarefa

GET /tarefa/{id} → Buscar tarefa por ID

GET /tarefa/tarefas → Listar todas as tarefas ativas

GET /tarefa/tarefas/filtrar → Filtrar tarefas por parâmetros (numero, titulo, responsavel, concluido)