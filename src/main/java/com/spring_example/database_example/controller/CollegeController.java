package com.spring_example.database_example.controller;

import com.spring_example.database_example.models.College;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.spring_example.database_example.repository.CollegeRepository;

import java.util.List;

@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    @Autowired
    private CollegeRepository collegeRepository;

    // Create
    @PostMapping
    public College createCollege(@RequestBody College college) {
        return collegeRepository.saveAndFlush(college);
    }

    // Read all
    @GetMapping
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public College getCollegeById(@PathVariable Integer id) {
        return collegeRepository.getOne(Long.valueOf(id));
    }

    // Update
   /* @PutMapping("/{id}")
    public College updateCollege(@PathVariable Integer id, @RequestBody College updatedCollege) {
        return collegeRepository.updateCollege(id, updatedCollege);
    }*/

    // Delete
    @DeleteMapping("/{id}")
    public String deleteCollege(@PathVariable Integer id) {
        collegeRepository.deleteById(Long.valueOf(id));
        return "College deleted successfully.";
    }
}
