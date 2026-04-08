package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.model.Teacher;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
@CrossOrigin(origins="*")
public class TeacherController {

    @Autowired
    private TeacherRepository repo;

    @Autowired
    private StudentRepository studentRepo;

    @PostMapping("/login")
    public Teacher login(@RequestBody Teacher t){
        return repo.findByUsernameAndPassword(t.getUsername(), t.getPassword());
    }

    @PostMapping("/register")
    public Teacher register(@RequestBody Teacher t){
        return repo.save(t);
    }

    @PostMapping("/add-student")
    public Student addStudent(@RequestBody Student s){
        return studentRepo.save(s);
    }

    @GetMapping("/all-students")
    public List<Student> getAll(){
        return studentRepo.findAll();
    }
}