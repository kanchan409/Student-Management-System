package com.example.service;

import com.example.exception.StudentNotFoundException;
import com.example.model.Student;
import com.example.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService
{
    @Autowired
    StudentRepository repository;

    public List<Student> getAllStudent()
    {
        return repository.findAll();
    }

    @Transactional
    public Student saveStudent(Student student)
    {
        return repository.save(student);
    }

    public Student getStudentById(int id)
    {
        return repository.findById(id).orElseThrow(()->new StudentNotFoundException("Student with this id " + id + " is not present"));
    }

    @Transactional
    public Student updateStudent(int id, Student student)
    {
        Student oldStudent=repository.findById(id).orElseThrow(()->new StudentNotFoundException("Employee with this id " + id + "is not present"));

        oldStudent.setName(student.getName());
        oldStudent.setCity(student.getCity());
        oldStudent.setAge(student.getAge());
        oldStudent.setMarks(student.getMarks());
        oldStudent.setDepartment(student.getDepartment());

        return oldStudent;
    }

    @Transactional
    public int deleteStudent(int id)
    {
        Boolean isPresent =repository.findById(id).isPresent();
        if (isPresent)
        {
            repository.deleteById(id);
            return id;
        }
        else
        {
            throw new StudentNotFoundException("Student with this id " + id + "is not present");
        }
    }

    public List<Student> getStudentByName(String name)
    {
        List<Student> studentList=repository.findByName(name);
        return studentList;
    }
}
