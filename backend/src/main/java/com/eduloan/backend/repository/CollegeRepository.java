package com.eduloan.backend.repository;

import com.eduloan.backend.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CollegeRepository extends JpaRepository<College, Long> {

    List<College> findByState(String state);

    List<College> findByStateAndCollegeNameStartingWith(
            String state,
            String letter
    );

    List<College> findByCollegeNameContainingIgnoreCase(
            String keyword
    );
}