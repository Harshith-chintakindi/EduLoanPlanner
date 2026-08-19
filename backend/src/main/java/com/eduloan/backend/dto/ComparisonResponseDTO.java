package com.eduloan.backend.dto;

public class ComparisonResponseDTO {

    private String collegeName;
    private double totalCost;

    public ComparisonResponseDTO(
            String collegeName,
            double totalCost) {

        this.collegeName = collegeName;
        this.totalCost = totalCost;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public double getTotalCost() {
        return totalCost;
    }
}