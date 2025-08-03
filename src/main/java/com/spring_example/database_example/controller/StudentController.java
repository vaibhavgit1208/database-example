package com.spring_example.database_example.controller;
import com.spring_example.database_example.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.spring_example.database_example.repository.StudentRepository;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository ;

    // Create
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.saveAndFlush(student);
    }

    // Read all
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentRepository.getOne(Long.valueOf(id));
    }

    // Update
   /* @PutMapping("/{id}")
    public <Student> Student updateStudent(@PathVariable Integer id, @RequestBody Student updatedStudent) {
        return studentRepository.saveAndFlush(id, updatedStudent);
    }
    */


    // Delete
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentRepository.deleteById(Long.valueOf(id));
        return "Student deleted successfully.";
    }
}
