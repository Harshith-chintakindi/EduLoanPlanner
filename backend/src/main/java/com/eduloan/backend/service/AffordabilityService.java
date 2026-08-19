package com.eduloan.backend.service;

import com.eduloan.backend.dto.AffordabilityResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class AffordabilityService {

    public AffordabilityResponseDTO calculateAffordability(
            String collegeName,
            double totalCost,
            double annualIncome) {

        double costPercentage =
                (totalCost / annualIncome) * 100;

        int score;
        String riskLevel;
        String recommendation;

        if (costPercentage <= 30) {

            score = 90;
            riskLevel = "LOW";
            recommendation = "Highly Affordable";

        } else if (costPercentage <= 60) {

            score = 70;
            riskLevel = "MEDIUM";
            recommendation = "Affordable with Planning";

        } else if (costPercentage <= 100) {

            score = 50;
            riskLevel = "HIGH";
            recommendation = "Consider Scholarships";

        } else {

            score = 20;
            riskLevel = "VERY HIGH";
            recommendation = "High Financial Risk";
        }

        return new AffordabilityResponseDTO(
                collegeName,
                totalCost,
                annualIncome,
                score,
                riskLevel,
                recommendation
        );
    }
}