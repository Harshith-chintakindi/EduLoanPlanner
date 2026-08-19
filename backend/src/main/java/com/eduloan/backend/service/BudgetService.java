package com.eduloan.backend.service;

import com.eduloan.backend.dto.BudgetRequestDTO;
import com.eduloan.backend.dto.BudgetResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class BudgetService {

    public BudgetResponseDTO checkAffordability(
            BudgetRequestDTO request) {

        double percentage =
                (request.getEmi() /
                        request.getMonthlyIncome()) * 100;

        String status;

        if (percentage <= 30) {
            status = "Affordable";
        }
        else if (percentage <= 50) {
            status = "Moderate Risk";
        }
        else {
            status = "High Risk";
        }

        return new BudgetResponseDTO(
                request.getMonthlyIncome(),
                request.getEmi(),
                Math.round(percentage * 100.0) / 100.0,
                status
        );
    }
}