package com.example.TestApp1.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TestApp1.entity.StudentEntity;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins="http://localhost:5173")
public class StudentController {

    //private final StudentEntity stud;

    // Get All Students
    @GetMapping
    public List<StudentEntity> getAllStudents() {

        List<StudentEntity> students = new ArrayList<>();

        students.add(new StudentEntity(1, "Nagaraju", "Java", 25000.0));
        students.add(new StudentEntity(2, "Ravi", "Python", 20000.0));
        students.add(new StudentEntity(3, "Kiran", "React", 15000.0));

        return students;
    }
}