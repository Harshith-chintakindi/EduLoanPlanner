package com.eduloan.backend.dto;

public class BudgetRequestDTO {

    private double monthlyIncome;
    private double emi;

    public BudgetRequestDTO() {
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public double getEmi() {
        return emi;
    }

    public void setEmi(double emi) {
        this.emi = emi;
    }
}