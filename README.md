Segue o `README.md` com a imagem de arquitetura e a captura de tela `view.png` referenciada por caminho relativo.

````markdown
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
git clone https://github.com/danilohbp/todo-list.git
cd todo-list-springboot
./mvnw spring-boot:run
````

Acesse:

* Interface web: [http://localhost:8080/tasks](http://localhost:8080/tasks)
* API REST: [http://localhost:8080/api/tasks](http://localhost:8080/api/tasks)

```

📌 Basta salvar:
- A imagem que criei (`A_2D_digital_diagram_illustrates_the_architecture_.png`) como `docs/arquitetura.png`
- Sua captura da tela inicial como `docs/view.png`

Quer que eu já gere também a **captura de tela estilizada** da tela inicial para incluir no `docs/view.png`?
```
