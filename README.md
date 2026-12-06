# First-Java-CRUD-REST

Mykhailo Sivak

Student ID: 72924

This application lets users manage customers using Vaadin interface and JSON REST API. It was built using **Spring Boot**, **Spring Data JPA**, **H2**, and **Vaadin**

## How to run

1. Clone the repository and enter the project directory:
   ```bash
   git clone https://github.com/vistula-team-project-73597/First-Java-CRUD-REST.git
   cd First-Java-CRUD-REST
   
2. Start the Spring Boot application using the Maven Wrapper:
    ```bash
   .\mvnw.cmd spring-boot:run (On windows)
   ./mvnw spring-boot:run (On linux)
   
3. Open the Vaadin web UI in your browser at `http://localhost:8080`

## API endpoints

| Method | Endpoint | Description | Success Status | Error Status |
| :--- | :--- | :--- | :--- |:--|
| `GET` | `/api/customers` | Retrieve all customers | `200 OK` | - |
| `GET` | `/api/customers?name={name}` | Filter customers by first or last name (case-insensitive) | `200 OK` | `400 Bad Request` |
| `GET` | `/api/customers/{id}` | Retrieve a single customer by ID | `200 OK` | `404 Not Found` |
| `POST` | `/api/customers` | Create a new customer | `201 Created` | `400 Bad Request` |
| `PUT` | `/api/customers/{id}` | Update an existing customer by ID | `200 OK` | `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/customers/{id}` | Delete a customer by ID | `204 No Content` | `404 Not Found` |
| `GET` | `/api/customers/statistics` | Retrieve total customer count and contributor ID | `200 OK` | - |
| `GET` | `/api/info` | Retrieve application metadata and student ID | `200 OK` | - |

## Example API requests

- `GET /api/customers`

![GET /api/customers](doc/2.png)

- `GET /api/customers?name={name}`

![GET /api/customers?name={name}](doc/7.png)

- `GET /api/customers/{id}`

![GET /api/customers/{id}](doc/3.png)

- `POST /api/customers`

![POST /api/customers](doc/4.png)

- `PUT /api/customers/{id}`

![PUT /api/customers/{id}](doc/5.png)

- `DELETE /api/customers/{id}`

![DELETE /api/customers/{id}](doc/6.png)

- `GET /api/customers/statistics`

![GET /api/customers/statistics](doc/9.png)

- `GET /api/info`

![GET /api/info](doc/8.png)

## Merged Pull Requests

- [Pull request in my repository](https://github.com/vistula-team-project-72924-new/First-Java-CRUD-REST/pull/1)
- [Pull request in my partner's repository](https://github.com/vistula-team-project-73597/First-Java-CRUD-REST/pull/1)
