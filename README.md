# 🛡️ DefencePrep – Backend Progress

## 📌 Overview

DefencePrep is a full-stack defence examination preparation platform currently under development. My contribution has been focused on designing and implementing the backend architecture using Spring Boot, PostgreSQL, Spring Security, and JWT Authentication.

---

# ✅ Backend Work Completed

## 🔐 Authentication & Authorization

- Implemented JWT-based Authentication
- Configured Spring Security
- Stateless Session Management
- BCrypt Password Encryption
- Role-Based Access Control (Admin & Student)
- Secure Login API
- User Registration API
- JWT Validation Filter
- AuthenticationManager & UserDetailsService Integration

---

## 👤 User Module

Implemented:

- User Registration
- User Login
- User Entity
- Role Management
- Password Encryption
- User Validation

---

## 📚 Exam Module

Implemented complete CRUD operations for Exams.

### Features

- Create Exam
- Update Exam
- Get All Exams
- Get Exam By ID
- Enable / Disable Exam
- Duplicate Exam Validation

---

## 📄 Paper Module

Implemented complete Paper Management.

### Features

- Create Paper
- Update Paper
- Get Papers
- Get Paper By ID
- Link Paper with Exam
- Duplicate Paper Validation

---

## 📖 Subject Module

Implemented Subject Management.

### Features

- Create Subject
- Update Subject
- Get Subjects
- Get Subject By ID
- Associate Subject with Paper

---

## 📝 Topic Module

Implemented Topic Management.

### Features

- Create Topic
- Update Topic
- Get Topics
- Get Topic By ID
- Associate Topic with Subject

---

# 🗄 Database Design

Designed a normalized relational database using PostgreSQL.

Current hierarchy:

```
Exam
   │
   ▼
Paper
   │
   ▼
Subject
   │
   ▼
Topic
```

Implemented relationships using Spring Data JPA.

- One Exam → Many Papers
- One Paper → Many Subjects
- One Subject → Many Topics

---

# 🏗 Backend Architecture

Implemented layered architecture.

```
Controller
      │
      ▼
Service
      │
      ▼
Repository
      │
      ▼
PostgreSQL
```

Additional Layers

- DTO
- Mapper
- Entity
- Configuration
- Security
- Exception Handling
- Validation

---

# 🔒 Security Features Implemented

- JWT Authentication
- Spring Security Configuration
- Custom JWT Filter
- UserDetailsService
- AuthenticationProvider
- AuthenticationManager
- BCrypt Password Encoding
- Role-Based Authorization
- Stateless Authentication

---

# ⚙ Technologies Used

### Backend

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT
- Maven

### Database

- PostgreSQL

### Tools

- IntelliJ IDEA
- Postman
- Git
- GitHub

---

# 📡 REST APIs Implemented

### Authentication

- Register User
- Login User

### Exam

- Create Exam
- Update Exam
- Get Exam
- Get All Exams

### Paper

- Create Paper
- Update Paper
- Get Papers

### Subject

- Create Subject
- Update Subject
- Get Subjects

### Topic

- Create Topic
- Update Topic
- Get Topics

---

# 🚧 Currently Working On

- Question Module
- Option Management
- Mock Test Module
- Student Test Flow
- Result Module

---

# 🔜 Planned Features

- Random Mock Test Generation
- Performance Analytics
- Student Dashboard
- Leaderboard
- AI-based Question Recommendation
- Docker Deployment
- AWS Deployment

---

# 📈 Backend Highlights

- Layered Architecture
- RESTful API Design
- DTO & Mapper Pattern
- Repository Pattern
- JWT Authentication
- Role-Based Authorization
- PostgreSQL Relational Database
- Database Normalization
- Global Exception Handling
- Validation
- Scalable Module-Based Design

---

## 📌 Current Project Status

| Module | Status |
|---------|--------|
| Authentication | ✅ Completed |
| User Module | ✅ Completed |
| Exam Module | ✅ Completed |
| Paper Module | ✅ Completed |
| Subject Module | ✅ Completed |
| Topic Module | ✅ Completed |
| Question Module | 🚧 In Progress |
| Mock Test Module | ⏳ Planned |
| Result Module | ⏳ Planned |

---

## 👨‍💻 Developed By

**Akash Kumar Singh**

Backend Developer | Java | Spring Boot | PostgreSQL | JWT | REST APIs
