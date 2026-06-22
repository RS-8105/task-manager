# Task Manager API

A secure Task Management REST API built using Spring Boot, Spring Security, JWT Authentication, and MySQL.

## Features

* User Registration & Login
* JWT Authentication
* User-specific Task Access (Authorization)
* Create, Read, Update, Delete Tasks
* Soft Delete & Restore Tasks
* Pagination
* Sorting
* Filtering by Task Status
* Global Exception Handling
* MySQL Database Integration

## Tech Stack

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* JWT (JSON Web Tokens)
* Maven

## Project Structure

```text
src/main/java
├── auth
├── common/config
├── security
├── task
│   ├── dto
│   ├── service
│   ├── controller
│   └── repository
├── user
└── GlobalExceptionHandling
```

## Authentication Endpoints

### Register User

```http
POST /api/auth/register
```

### Login User

```http
POST /api/auth/login
```

Returns a JWT token which must be included in future requests:

```http
Authorization: Bearer <token>
```

## Task Endpoints

### Create Task

```http
POST /task/create
```

### Get All Tasks

```http
GET /task/tasks
```

### Get Task By ID

```http
GET /task/{id}
```

### Update Task

```http
PUT /task/update/{id}
```

### Delete Task (Soft Delete)

```http
DELETE /task/delete/{id}
```

### Restore Task

```http
PATCH /task/restore/{id}
```

## Pagination Example

```http
GET /task/tasks?page=0&size=5
```

## Sorting Example

```http
GET /task/tasks?page=0&size=5&sortBy=dueDate&direction=desc
```

## Filtering Example

```http
GET /task/tasks?page=0&size=5&status=TODO
```

## Error Handling

Custom exceptions are handled globally using `@RestControllerAdvice`.

Example:

```http
404 Not Found
Task Not Found!
```

