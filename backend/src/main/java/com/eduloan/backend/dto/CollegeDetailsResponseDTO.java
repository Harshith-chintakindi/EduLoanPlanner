package com.eduloan.backend.dto;

public class CollegeDetailsResponseDTO {

    private String collegeName;
    private String state;
    private String city;

    private double tuitionFee;
    private double hostelFee;
    private double booksFee;
    private double miscFee;

    private double totalCost;

    public CollegeDetailsResponseDTO(
            String collegeName,
            String state,
            String city,
            double tuitionFee,
            double hostelFee,
            double booksFee,
            double miscFee,
            double totalCost) {

        this.collegeName = collegeName;
        this.state = state;
        this.city = city;
        this.tuitionFee = tuitionFee;
        this.hostelFee = hostelFee;
        this.booksFee = booksFee;
        this.miscFee = miscFee;
        this.totalCost = totalCost;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public String getState() {
        return state;
    }

    public String getCity() {
        return city;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public double getHostelFee() {
        return hostelFee;
    }

    public double getBooksFee() {
        return booksFee;
    }

    public double getMiscFee() {
        return miscFee;
    }

    public double getTotalCost() {
        return totalCost;
    }
}