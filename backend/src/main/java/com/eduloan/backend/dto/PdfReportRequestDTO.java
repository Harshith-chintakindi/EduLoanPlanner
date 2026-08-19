package com.eduloan.backend.dto;

public class PdfReportRequestDTO {

    private double annualIncome;

    private double interestRate;

    private int tenureYears;

    private double existingEMI;

    public double getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(double annualIncome) {
        this.annualIncome = annualIncome;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTenureYears() {
        return tenureYears;
    }

    public void setTenureYears(int tenureYears) {
        this.tenureYears = tenureYears;
    }

    public double getExistingEMI() {
        return existingEMI;
    }

    public void setExistingEMI(double existingEMI) {
        this.existingEMI = existingEMI;
    }
}