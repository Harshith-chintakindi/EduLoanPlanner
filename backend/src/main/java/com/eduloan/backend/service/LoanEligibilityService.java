package com.eduloan.backend.service;

import com.eduloan.backend.dto.LoanEligibilityResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class LoanEligibilityService {

    public LoanEligibilityResponseDTO checkEligibility(
            String collegeName,
            double requiredLoanAmount,
            double annualIncome,
            double existingEMI) {

        double loanPercentage =
                (requiredLoanAmount / annualIncome) * 100;

        int eligibilityScore;
        String loanStatus;
        String recommendedBank;

        if (loanPercentage <= 50) {

            eligibilityScore = 90;
            loanStatus = "APPROVED";
            recommendedBank = "SBI";

        } else if (loanPercentage <= 80) {

            eligibilityScore = 70;
            loanStatus = "CONDITIONALLY APPROVED";
            recommendedBank = "HDFC";

        } else if (loanPercentage <= 100) {

            eligibilityScore = 40;
            loanStatus = "HIGH RISK";
            recommendedBank = "ICICI";

        } else {

            eligibilityScore = 20;
            loanStatus = "REJECTED";
            recommendedBank = "NONE";
        }

        return new LoanEligibilityResponseDTO(
                collegeName,
                requiredLoanAmount,
                annualIncome,
                existingEMI,
                eligibilityScore,
                loanStatus,
                recommendedBank
        );
    }
}