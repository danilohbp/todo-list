# TODO List - Spring Boot

Aplicação de gerenciamento de tarefas (TODO List) construída com **Spring Boot**, **Thymeleaf** e **JPA/Hibernate**.

## Arquitetura

A aplicação segue o padrão **Controller → Service → Repository**, onde:
- O **Controller** lida com as requisições HTTP.
- O **Service** contém a lógica de negócio.
- O **Repository** acessa o banco de dados.

![Arquitetura](docs/images/arquitetura.png)

## Tela Inicial

A aplicação possui uma interface web responsiva para gerenciar tarefas:

![Tela Inicial](docs/images/view.png)

## Tecnologias Utilizadas
- Java 17+
- Spring Boot 3
- Spring Data JPA
- Thymeleaf
- H2 Database (memória)
- Bootstrap 5

## Como Executar

```bash
git clone https://github.com/seuusuario/todo-list-springboot.git
cd todo-list-springboot
./mvnw spring-boot:run