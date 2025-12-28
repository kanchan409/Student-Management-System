package com.example.controller;

import com.example.model.Student;
import com.example.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/student")
public class StudentController
{
    @Autowired
    StudentService service;

    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = service.getAllStudent();
        return ResponseEntity.ok(studentList);
    }

    @PostMapping("/save")
    public ResponseEntity<Student> saveStudent(@Valid @RequestBody Student student) {
        Student student1 = service.saveStudent(student);
        return ResponseEntity.ok(student1);
    }

    @GetMapping("/byId/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        Student student = service.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @Valid @RequestBody Student student) {
        Student updatedStudent = service.updateStudent(id, student);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Integer> deleteStudent(@PathVariable int id) {
        int studentId = service.deleteStudent(id);
        return ResponseEntity.ok(studentId);
    }

    @GetMapping("/byName/{name}")
    public ResponseEntity<List<Student>> getStudentByName(@PathVariable String name) {
        List<Student> students = service.getStudentByName(name);
        return ResponseEntity.ok(students);
    }
}

