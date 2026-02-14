# 🎬 BookMyShow Backend (Spring Boot)

A simplified backend clone of BookMyShow built using **Spring Boot**, **Spring Security**, **JWT Authentication**, and **MySQL**.

This project demonstrates real-world backend concepts including authentication, role-based authorization, booking logic, and seat management.

---

## 🚀 Tech Stack

- Java 17+
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- MySQL
- Maven

---

## 🔐 Features

### Authentication & Authorization
- User Registration
- User Login
- JWT Token Generation
- Role-Based Access Control
    - ROLE_USER
    - ROLE_ADMIN
- Method-level security using `@PreAuthorize`

---

### 🎥 Movie Management
- Add Movie (Admin Only)
- Update Movie (Admin Only)
- Delete Movie (Admin Only)
- Get All Movies
- Get Movie By ID

---

### 🏢 Theater & Screen Management
- Create Theater
- Update Theater
- Delete Theater
- Create Screens

---

### 🎞 Show Management
- Create Show
- Get Shows by Movie
- Get Shows by City
- Get Shows by Date Range

---

### 🎟 Booking System
- Create Booking
- Cancel Booking
- Seat Locking Logic
- Seat Status:
  - AVAILABLE
  - LOCKED
  - BOOKED

---

### 💳 Payment Simulation
- Payment created during booking
- Payment status update
- Refund on cancellation

---

## 🔑 API Authentication Flow

1. Register user  
2. Login → Receive JWT Token  
3. Use token in header:

```
Authorization: Bearer <JWT_TOKEN>
```

All protected APIs require token.

---

## 🔒 Role-Based Access

| Endpoint | Access |
|----------|--------|
| /api/auth/register | Public |
| /api/auth/login | Public |
| /api/movies/add | ADMIN |
| /api/movies | USER / ADMIN |
| /api/bookings | USER |
| /api/users | ADMIN |

---

## 🗄 Database Tables

- users
- movies
- theaters
- screens
- shows
- seats
- show_seats
- bookings
- payments

---

## 🛠 How To Run

Clone project:

```
git clone https://github.com/yourusername/bookmyshow-backend.git
```

Configure MySQL in:

```
application.properties
```

Run:

```
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

---

## 🧠 Concepts Demonstrated

- JWT Authentication
- Spring Security Filter Chain
- Role-Based Authorization
- Entity Relationships (JPA)
- Transaction Management
- DTO Mapping
- Custom Exception Handling
- REST API Design

---

## 👨‍💻 Author
**Prajwal Teradal**

- GitHub: https://github.com/Prajwal-Teradal
- LinkedIn: https://www.linkedin.com/in/prajwal-teradal-b25997298/
- Email: prajwalteradal2005@gmail.com

Developed as a backend learning project to understand secure application development using Spring Boot.
