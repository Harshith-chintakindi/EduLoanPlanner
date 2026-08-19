package com.eduloan.backend.dto;
public class LoanOfferDTO {
    private String bankName;
    private double interestRate;
    private double emi;
    private double totalInterest;
    private double totalRepayment;
    public LoanOfferDTO(
            String bankName,
            double interestRate,
            double emi,
            double totalInterest,
            double totalRepayment) {
        this.bankName = bankName;
        this.interestRate = interestRate;
        this.emi = emi;
        this.totalInterest = totalInterest;
        this.totalRepayment = totalRepayment;
    }

    public String getBankName() {
        return bankName;
    }

    public double getInterestRate() {
        return interestRate;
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