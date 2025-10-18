package com.tnsif.placement.controller;

import com.tnsif.placement.entity.College;
import com.tnsif.placement.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    // Create a new College (POST)
    @PostMapping
    public College createCollege(@RequestBody College college) {
        return collegeService.saveCollege(college);
    }

    // Create multiple Colleges (POST /bulk)
    @PostMapping("/bulk")
    public List<College> createColleges(@RequestBody List<College> colleges) {
        return collegeService.saveAllColleges(colleges);
    }

    // Get all Colleges (GET)
    @GetMapping
    public List<College> getAllColleges() {
        return collegeService.getAllColleges();
    }

    // Get College by ID (GET)
    @GetMapping("/{id}")
    public College getCollegeById(@PathVariable Long id) {
        return collegeService.getCollegeById(id);
    }

    // Update College by ID (PUT)
    @PutMapping("/{id}")
    public College updateCollege(@PathVariable Long id, @RequestBody College college) {
        return collegeService.updateCollege(id, college);
    }

    // Delete College by ID (DELETE)
    @DeleteMapping("/{id}")
    public String deleteCollege(@PathVariable Long id) {
        collegeService.deleteCollege(id);
        return "College with ID " + id + " deleted successfully!";
    }
}
