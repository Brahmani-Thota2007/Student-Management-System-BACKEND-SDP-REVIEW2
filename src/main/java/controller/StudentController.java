package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins="*")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping("/register")
    public Student register(@RequestBody Student s){
        return repo.save(s);
    }

    @PostMapping("/login")
    public Student login(@RequestBody Student s){
        return repo.findByEmailAndPassword(s.getEmail(), s.getPassword());
    }
}