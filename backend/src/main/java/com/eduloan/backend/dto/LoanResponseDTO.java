package com.eduloan.backend.dto;

public class LoanResponseDTO {

    private double emi;
    private double totalInterest;
    private double totalRepayment;

    public LoanResponseDTO() {
    }

    public LoanResponseDTO(double emi,
                           double totalInterest,
                           double totalRepayment) {
        this.emi = emi;
        this.totalInterest = totalInterest;
        this.totalRepayment = totalRepayment;
    }

    public double getEmi() {
        return emi;
    }

    public void setEmi(double emi) {
        this.emi = emi;
    }

    public double getTotalInterest() {
        return totalInterest;
    }

    public void setTotalInterest(double totalInterest) {
        this.totalInterest = totalInterest;
    }

    public double getTotalRepayment() {
        return totalRepayment;
    }

    public void setTotalRepayment(double totalRepayment) {
        this.totalRepayment = totalRepayment;
    }
}