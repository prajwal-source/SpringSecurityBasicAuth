package com.Notes.notes_app.controller;

import com.Notes.notes_app.models.Student;
import com.Notes.notes_app.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    @Autowired
    private StudentRepo repo;
    @PostMapping("/student")
    public Student save(@RequestBody Student student) {
         repo.save(student);
         return student;
    }

    @GetMapping("/student")
    public List<Student> getAll() {
        return repo.findAll();
    }
}
