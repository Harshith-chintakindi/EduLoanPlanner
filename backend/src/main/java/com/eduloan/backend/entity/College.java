package com.eduloan.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "College name is required")
    private String collegeName;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "City is required")
    private String city;

    @NotNull(message = "Tuition fee is required")
    @Positive(message = "Tuition fee must be greater than 0")
    private Double tuitionFee;

    @NotNull(message = "Hostel fee is required")
    @Positive(message = "Hostel fee must be greater than 0")
    private Double hostelFee;

    @NotNull(message = "Books fee is required")
    @Positive(message = "Books fee must be greater than 0")
    private Double booksFee;

    @NotNull(message = "Misc fee is required")
    @Positive(message = "Misc fee must be greater than 0")
    private Double miscFee;

    public College() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(Double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public Double getHostelFee() {
        return hostelFee;
    }

    public void setHostelFee(Double hostelFee) {
        this.hostelFee = hostelFee;
    }

    public Double getBooksFee() {
        return booksFee;
    }

    public void setBooksFee(Double booksFee) {
        this.booksFee = booksFee;
    }

    public Double getMiscFee() {
        return miscFee;
    }

    public void setMiscFee(Double miscFee) {
        this.miscFee = miscFee;
    }
}