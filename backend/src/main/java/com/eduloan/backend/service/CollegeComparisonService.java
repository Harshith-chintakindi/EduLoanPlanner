package com.eduloan.backend.service;

import com.eduloan.backend.dto.CollegeComparisonResultDTO;
import com.eduloan.backend.dto.ComparisonResponseDTO;
import com.eduloan.backend.entity.College;
import com.eduloan.backend.repository.CollegeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CollegeComparisonService {

    @Autowired
    private CollegeRepository collegeRepository;

    public CollegeComparisonResultDTO compareColleges(
            List<Long> ids) {

        List<ComparisonResponseDTO> colleges =
                new ArrayList<>();

        String bestChoice = "";
        double lowestCost = Double.MAX_VALUE;

        for (Long id : ids) {

            College college =
                    collegeRepository.findById(id)
                            .orElse(null);

            if (college == null) {
                continue;
            }

            double totalCost =
                    college.getTuitionFee()
                            + college.getHostelFee()
                            + college.getBooksFee()
                            + college.getMiscFee();

            colleges.add(
                    new ComparisonResponseDTO(
                            college.getCollegeName(),
                            totalCost
                    )
            );

            if (totalCost < lowestCost) {

                lowestCost = totalCost;
                bestChoice = college.getCollegeName();
            }
        }

        return new CollegeComparisonResultDTO(
                colleges,
                bestChoice,
                "Lowest Total Cost"
        );
    }
}