package com.eduloan.backend.service;

import com.eduloan.backend.dto.*;
import com.eduloan.backend.entity.College;
import com.eduloan.backend.repository.CollegeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnhancedComparisonService {

    @Autowired
    private CollegeRepository collegeRepository;

    @Autowired
    private EMIService emiService;

    public EnhancedComparisonResultDTO compareColleges(
            List<Long> ids,
            double annualIncome,
            double interestRate,
            int tenureYears) {

        List<EnhancedComparisonDTO> result =
                new ArrayList<>();

        String bestChoice = "";
        int highestScore = -1;
        double lowestEmi = Double.MAX_VALUE;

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

            LoanResponseDTO emiResponse =
                    emiService.calculateEMI(
                            totalCost,
                            interestRate,
                            tenureYears
                    );

            double costPercentage =
                    (totalCost / annualIncome) * 100;

            int affordabilityScore;
            String riskLevel;

            if (costPercentage <= 30) {
                affordabilityScore = 90;
                riskLevel = "LOW";
            }
            else if (costPercentage <= 60) {
                affordabilityScore = 70;
                riskLevel = "MEDIUM";
            }
            else if (costPercentage <= 100) {
                affordabilityScore = 50;
                riskLevel = "HIGH";
            }
            else {
                affordabilityScore = 20;
                riskLevel = "VERY HIGH";
            }

            result.add(
                    new EnhancedComparisonDTO(
                            college.getCollegeName(),
                            totalCost,
                            emiResponse.getEmi(),
                            affordabilityScore,
                            riskLevel
                    )
            );

            if (affordabilityScore > highestScore) {

                highestScore = affordabilityScore;
                lowestEmi = emiResponse.getEmi();
                bestChoice = college.getCollegeName();
            }
            else if (
                    affordabilityScore == highestScore &&
                            emiResponse.getEmi() < lowestEmi) {

                lowestEmi = emiResponse.getEmi();
                bestChoice = college.getCollegeName();
            }
        }

        return new EnhancedComparisonResultDTO(
                result,
                bestChoice,
                "Highest Affordability Score and Lowest EMI"
        );
    }
}