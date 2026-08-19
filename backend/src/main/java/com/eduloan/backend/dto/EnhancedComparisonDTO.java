package com.eduloan.backend.dto;

public class EnhancedComparisonDTO {

    private String collegeName;

    private double totalCost;

    private double emi;

    private int affordabilityScore;

    private String riskLevel;

    public EnhancedComparisonDTO(
            String collegeName,
            double totalCost,
            double emi,
            int affordabilityScore,
            String riskLevel) {

        this.collegeName = collegeName;
        this.totalCost = totalCost;
        this.emi = emi;
        this.affordabilityScore = affordabilityScore;
        this.riskLevel = riskLevel;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getEmi() {
        return emi;
    }

    public int getAffordabilityScore() {
        return affordabilityScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }
}