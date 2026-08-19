package com.eduloan.backend.service;

import com.eduloan.backend.entity.College;
import com.eduloan.backend.repository.CollegeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.eduloan.backend.exception.CollegeNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@Service
public class CollegeService {

    @Autowired
    private CollegeRepository collegeRepository;

    public College saveCollege(College college) {
        return collegeRepository.save(college);
    }

    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    public College getCollegeById(Long id) {

        return collegeRepository.findById(id)
                .orElseThrow(() ->
                        new CollegeNotFoundException(
                                "College not found with id: " + id
                        ));
    }

    public List<College> getCollegesByState(String state) {
        return collegeRepository.findByState(state);
    }

    public List<College> getCollegesByStateAndLetter(
            String state,
            String letter) {

        return collegeRepository
                .findByStateAndCollegeNameStartingWith(
                        state,
                        letter
                );
    }

    public List<College> searchColleges(
            String keyword) {

        return collegeRepository
                .findByCollegeNameContainingIgnoreCase(
                        keyword
                );
    }
    public void deleteCollege(Long id) {
        collegeRepository.deleteById(id);
    }
    public Page<College> getCollegesPaginated(
            int page,
            int size) {

        return collegeRepository.findAll(
                PageRequest.of(page, size)
        );
    }
}