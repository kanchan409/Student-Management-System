# 🚀 Student Management System

A Spring Boot REST API for managing student records using MySQL.

---

## 🛠️ Tech Stack
- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Maven**
- **REST API**
- **Git & GitHub**

---

## ✨ Features
- ✅ Add a new student
- 📄 View all students
- 🔍 View student by ID
- 🧾 View student by Name
- ✏️ Update student
- ❌ Delete student
- ⚠️ Global exception handling

---

## 🔗 API Endpoints

### 📌 Save Student
POST /api/student/save

```json
{
  "name": "Rahul",
  "city": "Gondia",
  "age": 41,
  "marks": 95,
  "department": "Computer Science"
}
```

### 📌 Other APIs
- GET /api/student/all
- GET /api/student/byId/{id}
- GET /api/student/byName/{name}
- PUT /api/student/update/{id}
- DELETE /api/student/delete/{id}

---

### 👩‍💻 Author
Kanchan Kapgate
