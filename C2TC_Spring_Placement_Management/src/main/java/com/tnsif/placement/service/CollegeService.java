package com.tnsif.placement.service;

import com.tnsif.placement.entity.College;
import java.util.List;

public interface CollegeService {

    // Save a single college
    College saveCollege(College college);

    // Save multiple colleges
    List<College> saveAllColleges(List<College> colleges);

    // Fetch all colleges
    List<College> getAllColleges();

    // Fetch college by ID
    College getCollegeById(Long id);

    // Update college by ID
    College updateCollege(Long id, College college);

    // Delete college by ID
    void deleteCollege(Long id);
}
