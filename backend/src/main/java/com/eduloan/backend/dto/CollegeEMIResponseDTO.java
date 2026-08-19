package com.eduloan.backend.dto;

public class CollegeEMIResponseDTO {

    private String collegeName;
    private double totalCost;
    private double emi;
    private double totalInterest;
    private double totalRepayment;

    public CollegeEMIResponseDTO(
            String collegeName,
            double totalCost,
            double emi,
            double totalInterest,
            double totalRepayment) {

        this.collegeName = collegeName;
        this.totalCost = totalCost;
        this.emi = emi;
        this.totalInterest = totalInterest;
        this.totalRepayment = totalRepayment;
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
}