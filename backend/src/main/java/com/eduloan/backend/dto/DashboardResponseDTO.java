package com.eduloan.backend.dto;

public class DashboardResponseDTO {

    private String collegeName;
    private double totalCost;
    private double emi;
    private double totalInterest;
    private double totalRepayment;
    private double monthlyIncome;
    private double emiPercentage;
    private String affordabilityStatus;

    public DashboardResponseDTO(
            String collegeName,
            double totalCost,
            double emi,
            double totalInterest,
            double totalRepayment,
            double monthlyIncome,
            double emiPercentage,
            String affordabilityStatus) {

        this.collegeName = collegeName;
        this.totalCost = totalCost;
        this.emi = emi;
        this.totalInterest = totalInterest;
        this.totalRepayment = totalRepayment;
        this.monthlyIncome = monthlyIncome;
        this.emiPercentage = emiPercentage;
        this.affordabilityStatus = affordabilityStatus;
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

    public double getTotalInterest() {
        return totalInterest;
    }

    public double getTotalRepayment() {
        return totalRepayment;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public double getEmiPercentage() {
        return emiPercentage;
    }

    public String getAffordabilityStatus() {
        return affordabilityStatus;
    }
}