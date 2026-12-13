# Campus Lost & Found Management REST API

## 1. Project Overview

The Campus Lost & Found Management System is a REST API-based application developed using Spring Boot. It helps students report lost and found items within a college campus.

Students can register, report lost or found items, search for items, update their own reports, and manage their reported items. An Admin can view registered students, view all reported items, and delete inappropriate or unnecessary item reports.

## 2. Project Objectives

- Provide a centralized platform for lost and found items.
- Help students find their missing belongings.
- Allow students to report lost and found items.
- Maintain student and item information in a database.
- Provide secure access using authentication and authorization.
- Allow Admin to manage reported items.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 3.5.7 | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and authorization |
| MariaDB | Database |
| Maven | Dependency management and build |
| Eclipse IDE | Development environment |
| Postman | API testing |
| XAMPP | MariaDB server |

## 4. Main Features

### Student Module
- Student registration.
- Secure password storage using BCrypt encryption.
- Student authentication using HTTP Basic Authentication.
- Add lost or found items.
- View all reported items.
- Search items by name.
- Filter items by category, status, and location.
- View personal reported items.
- Update own item details.
- Update item status.
- Delete own item reports.
- Students cannot modify another student's reports.

### Admin Module
- Admin authentication.
- Admin dashboard.
- View all registered students.
- View all reported items.
- View item details by ID.
- Delete reported items.
- Admin-only access to administrative APIs.

## 5. Item Status

The system supports two item statuses:

- LOST
- FOUND

## 6. REST API Endpoints

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a student |

### Item APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/items` | Add a new item |
| GET | `/api/items` | View all items |
| GET | `/api/items/{id}` | View item by ID |
| GET | `/api/items/search?name=College` | Search by item name |
| GET | `/api/items/category/{category}` | Search by category |
| GET | `/api/items/status/{status}` | Filter by status |
| GET | `/api/items/location?location=Library` | Search by location |
| GET | `/api/items/my-items` | View logged-in student's items |
| PUT | `/api/items/{id}` | Update own item |
| PATCH | `/api/items/{id}/status?status=FOUND` | Update item status |
| DELETE | `/api/items/{id}` | Delete own item |

### Admin APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/admin/dashboard` | View Admin dashboard |
| GET | `/api/admin/students` | View all registered students |
| GET | `/api/admin/items` | View all reported items |
| GET | `/api/admin/items/{id}` | View item details |
| DELETE | `/api/admin/items/{id}` | Delete an item as Admin |

**Base URL:** `http://localhost:8080`

## 7. Database Setup

1. Start Apache and MySQL/MariaDB from XAMPP.
2. Open phpMyAdmin.
3. Create a database named:

`campus_lost_found`

4. Configure the database connection in the Spring Boot application's `application.properties` file.
5. Run the Spring Boot application.

The application uses Spring Data JPA to manage database operations. The Student table is created through JPA configuration. The Items table stores reported item information and its associated student ID.

## 8. Security

The application uses Spring Security with HTTP Basic Authentication.

- Student registration is publicly accessible.
- Other APIs require authentication.
- Admin APIs require the ADMIN role.
- Student APIs enforce item ownership for update, delete, and status changes.
- Passwords are stored using BCrypt hashing.
- Password fields are excluded from JSON responses.

## 9. API Testing

The APIs were tested using Postman.

Important test scenarios include:

- Successful student registration.
- Successful login/authentication.
- Adding, viewing, updating, and deleting items.
- Searching and filtering items.
- Preventing students from modifying another student's items.
- Preventing students from accessing Admin APIs.
- Checking invalid input and duplicate email errors.

### HTTP Response Codes

| Status Code | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |
| 500 | Internal Server Error |

## 10. How to Run the Project

1. Install JDK 21.
2. Install Eclipse IDE.
3. Install XAMPP.
4. Start MariaDB/MySQL.
5. Import the project into Eclipse as an Existing Maven Project.
6. Configure the database connection.
7. Update Maven dependencies.
8. Run `LostfoundApplication.java` as a Spring Boot Application.
9. Open Postman.
10. Test the REST API endpoints.

The application runs at:

`http://localhost:8080`

## 11. Project Structure

```text
lostfound
│
├── src/main/java
│   └── com/campus/lostfound
│       │
│       ├── admin
│       │   └── AdminController.java
│       │
│       ├── auth
│       │   ├── AuthController.java
│       │   ├── AuthService.java
│       │   ├── SecurityConfig.java
│       │   ├── StudentDetailsService.java
│       │   └── EmailAlreadyExistsException.java
│       │
│       ├── controller
│       │   └── ItemController.java
│       │
│       ├── entity
│       │   ├── Item.java
│       │   ├── ItemNotFoundException.java
│       │   └── GlobalExceptionHandler.java
│       │
│       ├── repository
│       │   └── ItemRepository.java
│       │
│       ├── service
│       │   └── ItemService.java
│       │
│       └── user
│           ├── Student.java
│           └── StudentRepository.java
│
├── src/main/resources
│   └── application.properties
│
├── src/test/java
│
├── pom.xml
└── README.md
```

## 12. Build and Testing Result

The project was built successfully using Maven.

- Maven Build: SUCCESS
- Tests Run: 1
- Failures: 0
- Errors: 0
- Skipped: 0

## 13. Conclusion

The Campus Lost & Found Management REST API provides a centralized solution for managing lost and found items within a college campus. It uses Spring Boot, Spring Security, and MariaDB to provide item management, student authentication, ownership-based access control, and administrative functionality.