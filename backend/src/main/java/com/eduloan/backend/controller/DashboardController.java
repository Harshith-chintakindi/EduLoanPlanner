package com.eduloan.backend.controller;

import com.eduloan.backend.dto.DashboardResponseDTO;
import com.eduloan.backend.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/{collegeId}")
    public DashboardResponseDTO getDashboard(
            @PathVariable Long collegeId,
            @RequestParam double interestRate,
            @RequestParam int tenureYears,
            @RequestParam double monthlyIncome) {

        return dashboardService.getDashboard(
                collegeId,
                interestRate,
                tenureYears,
                monthlyIncome
        );
    }
}