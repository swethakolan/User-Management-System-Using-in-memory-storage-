# User Management System (Spring Boot)

## 📌 Project Overview

This is my **first Spring Boot application**, built to understand and practice core backend concepts using a **User Management System**.

The application provides basic **CRUD operations** (Create, Read, Update, Delete) for users using custom REST APIs. This project is **not production-ready**, but it helped me build a strong foundation in Spring Boot fundamentals.

---

## 🚀 Features Implemented

* Create a user
* Get all users
* Get user by ID
* Update user details
* Delete user
* Custom REST endpoints
* Global exception handling

---

## 🧠 Concepts Learned

While building this project, I understood the following Spring Boot concepts:

### 🔹 REST APIs

* Created REST endpoints using `@RestController`
* Used HTTP methods: `GET`, `POST`, `PUT`, `DELETE`

### 🔹 Request Handling

* Difference between `@RequestParam` and `@PathVariable`
* Handling input data using request parameters and path variables

### 🔹 Response Handling

* Used `ResponseEntity` to:

  * Control HTTP status codes
  * Send meaningful API responses

### 🔹 Exception Handling

* Created custom exceptions (e.g., `UserNotFoundException`)
* Implemented **global exception handling** using `@RestControllerAdvice`
* Returned structured error responses with status codes

### 🔹 Logging

* Used **SLF4J with Logback** (default in Spring Boot)
* Understood logging levels: `INFO`, `DEBUG`, `WARN`, `ERROR`
* Avoided `System.out.println()` and followed logging best practices

---

## 🏗 Project Structure

```
com.example.SpringBootApi
│
├── Controller        # REST Controllers
├── Services          # Business logic
├── Model             # User model
├── Exceptions        # Custom exceptions & global handler
├── AppRunner         # Application startup logic
└── SpringBootApiApplication
```

---

## 🛠 Technologies Used

* Java
* Spring Boot
* REST APIs
* Maven
* Postman (for API testing)

---

## ⚠ Limitations

* No real database (used in-memory data structure for learning)
* No authentication or authorization
* Not optimized for production use

---

## 🎯 Purpose of This Project

The main goal of this project was to:

* Learn Spring Boot basics
* Understand layered architecture
* Gain confidence in building REST APIs
* Practice exception handling and logging

---

## 📌 Conclusion

This project represents my **learning journey into Spring Boot**. It helped me understand how backend applications are structured and how REST APIs work. I plan to enhance this project in the future by adding a database, validation, and security.

---

⭐ *This is a beginner-level project created for learning purposes.*
