# Student Management System

A Spring Boot REST API for managing student records using MySQL.

---

## Technology Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- Jakarta Validation

---

## Features
- Save student
- Get all students
- Get student by ID
- Get student by name
- Update student
- Delete student
- Validation
- Global Exception Handling

---

## Run Project
1. Open project in IntelliJ
2. Configure MySQL credentials in `application.properties`
3. Create database `springboot`
4. Run `StudentManagementSystemApplication`
5. Test APIs using Postman

---

## API Endpoints

### Save Student
`POST /api/student/save`

```json
{
  "name": "Rahul",
  "city": "Gondia",
  "age": 41,
  "marks": 95,
  "department": "Computer Science"
}
Other APIs
GET /api/student/all

GET /api/student/byId/{id}

GET /api/student/byName/{name}

PUT /api/student/update/{id}

DELETE /api/student/delete/{id}

Author
Kanchan Kapgate