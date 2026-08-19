package com.eduloan.backend.dto;

public class LoanEligibilityResponseDTO {

    private String collegeName;

    private double requiredLoanAmount;

    private double annualIncome;

    private double existingEMI;

    private int eligibilityScore;

    private String loanStatus;

    private String recommendedBank;

    public LoanEligibilityResponseDTO(
            String collegeName,
            double requiredLoanAmount,
            double annualIncome,
            double existingEMI,
            int eligibilityScore,
            String loanStatus,
            String recommendedBank) {

        this.collegeName = collegeName;
        this.requiredLoanAmount = requiredLoanAmount;
        this.annualIncome = annualIncome;
        this.existingEMI = existingEMI;
        this.eligibilityScore = eligibilityScore;
        this.loanStatus = loanStatus;
        this.recommendedBank = recommendedBank;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public double getRequiredLoanAmount() {
        return requiredLoanAmount;
    }

    public double getAnnualIncome() {
        return annualIncome;
    }

    public double getExistingEMI() {
        return existingEMI;
    }

    public int getEligibilityScore() {
        return eligibilityScore;
    }

    public String getLoanStatus() {
        return loanStatus;
    }

    public String getRecommendedBank() {
        return recommendedBank;
    }
}