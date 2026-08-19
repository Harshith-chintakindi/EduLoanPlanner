package com.eduloan.backend.dto;

public class BudgetResponseDTO {

    private double monthlyIncome;
    private double emi;
    private double emiPercentage;
    private String affordabilityStatus;

    public BudgetResponseDTO(
            double monthlyIncome,
            double emi,
            double emiPercentage,
            String affordabilityStatus) {

        this.monthlyIncome = monthlyIncome;
        this.emi = emi;
        this.emiPercentage = emiPercentage;
        this.affordabilityStatus = affordabilityStatus;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public double getEmi() {
        return emi;
    }

    public double getEmiPercentage() {
        return emiPercentage;
    }

    public String getAffordabilityStatus() {
        return affordabilityStatus;
    }
}