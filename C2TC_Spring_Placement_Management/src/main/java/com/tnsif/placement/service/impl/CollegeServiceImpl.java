package com.tnsif.placement.service.impl;

import com.tnsif.placement.entity.College;
import com.tnsif.placement.repository.CollegeRepository;
import com.tnsif.placement.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CollegeServiceImpl implements CollegeService {

    @Autowired
    private CollegeRepository collegeRepository;

    // Save a single college
    @Override
    public College saveCollege(College college) {
        return collegeRepository.save(college);
    }

    // Save multiple colleges
    @Override
    public List<College> saveAllColleges(List<College> colleges) {
        return collegeRepository.saveAll(colleges);
    }

    // Fetch all colleges
    @Override
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    // Fetch college by ID
    @Override
    public College getCollegeById(Long id) {
        Optional<College> college = collegeRepository.findById(id);
        return college.orElse(null); // You can throw exception if not found
    }

    // Update college by ID
    @Override
    public College updateCollege(Long id, College college) {
        College existingCollege = collegeRepository.findById(id)
                .orElse(null); // Or throw exception if not found
        if (existingCollege != null) {
            existingCollege.setCollegeName(college.getCollegeName());
            existingCollege.setCollegeAddress(college.getCollegeAddress());
            existingCollege.setCollegeCity(college.getCollegeCity());
            existingCollege.setCollegeState(college.getCollegeState());
            existingCollege.setCollegeEmail(college.getCollegeEmail());
            existingCollege.setCollegePhone(college.getCollegePhone());
            return collegeRepository.save(existingCollege);
        } else {
            return null;
        }
    }

    // Delete college by ID
    @Override
    public void deleteCollege(Long id) {
        collegeRepository.deleteById(id);
    }
}
