# First Java CRUD - REST API Extension

## Student Information

- Name: Mustafa Asim Bal
- Student ID: 70209
- Application version: 1.0.0

## Project Description

A Spring Boot customer management application with a REST API
and a web-based graphical user interface.

## Technologies

- Java 25
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- HTML, CSS and JavaScript

## Running the Application

Run the following command:

    ./mvnw spring-boot:run

Open http://localhost:8080 in your browser.

The application uses an in-memory H2 database.
Data is reset when the application restarts.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/customers | List all customers |
| GET | /api/customers/statistics | Current database customer count and contributor student ID |
| GET | /api/customers/{id} | Find customer by ID |
| POST | /api/customers | Create customer |
| PUT | /api/customers/{id} | Update customer |
| DELETE | /api/customers/{id} | Delete customer |
| GET | /api/customers?name=John | Filter by name |
| GET | /api/info | Application information |

## Example Requests

List customers:

    curl -i http://localhost:8080/api/customers

Create a customer:

    curl -i -X POST http://localhost:8080/api/customers \
    -H "Content-Type: application/json" \
    -d '{"name":"John Smith","email":"john@example.com"}'

Update a customer:

    curl -i -X PUT http://localhost:8080/api/customers/1 \
    -H "Content-Type: application/json" \
    -d '{"name":"John Updated","email":"updated@example.com"}'

Filter customers:

    curl -i "http://localhost:8080/api/customers?name=John"

Delete a customer:

    curl -i -X DELETE http://localhost:8080/api/customers/1

## Customer Statistics

Partner contribution by student **78453**:

```powershell
Invoke-RestMethod -Uri 'http://localhost:8080/api/customers/statistics' -Method Get
```

Returns **HTTP 200 OK** with JSON (example for an empty database):

```json
{
  "totalCustomers": 0,
  "contributorStudentId": "78453"
}
```

`totalCustomers` is calculated from the application database on every request
and reflects customer creation and deletion. `contributorStudentId` is a string.

## HTTP Status Codes

- 200 OK
- 201 Created
- 204 No Content
- 400 Bad Request
- 404 Not Found

## Testing Documentation

REST API test screenshots are available in the doc directory.

## Team Collaboration

- Partner Student ID: 78453
- Incoming Pull Request: Pending
- Outgoing Pull Request: Pending
- Statistics endpoint: Implemented by partner 78453 at `GET /api/customers/statistics`
