package com.eduloan.backend.dto;

import java.util.List;

public class EnhancedComparisonResultDTO {

    private List<EnhancedComparisonDTO> colleges;

    private String bestChoice;

    private String reason;

    public EnhancedComparisonResultDTO(
            List<EnhancedComparisonDTO> colleges,
            String bestChoice,
            String reason) {

        this.colleges = colleges;
        this.bestChoice = bestChoice;
        this.reason = reason;
    }

    public List<EnhancedComparisonDTO> getColleges() {
        return colleges;
    }

    public String getBestChoice() {
        return bestChoice;
    }

    public String getReason() {
        return reason;
    }
}