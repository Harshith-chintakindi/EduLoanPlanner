package com.eduloan.backend.dto;

public class AffordabilityResponseDTO {

    private String collegeName;
    private double totalCost;
    private double annualIncome;

    private int affordabilityScore;
    private String riskLevel;
    private String recommendation;

    public AffordabilityResponseDTO(
            String collegeName,
            double totalCost,
            double annualIncome,
            int affordabilityScore,
            String riskLevel,
            String recommendation) {

        this.collegeName = collegeName;
        this.totalCost = totalCost;
        this.annualIncome = annualIncome;
        this.affordabilityScore = affordabilityScore;
        this.riskLevel = riskLevel;
        this.recommendation = recommendation;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getAnnualIncome() {
        return annualIncome;
    }

    public int getAffordabilityScore() {
        return affordabilityScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public String getRecommendation() {
        return recommendation;
    }
}