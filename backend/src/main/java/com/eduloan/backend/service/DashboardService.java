package com.eduloan.backend.service;

import com.eduloan.backend.dto.*;
import com.eduloan.backend.entity.College;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private CollegeService collegeService;

    @Autowired
    private EMIService emiService;

    @Autowired
    private BudgetService budgetService;

    public DashboardResponseDTO getDashboard(
            Long collegeId,
            double interestRate,
            int tenureYears,
            double monthlyIncome) {

        College college =
                collegeService.getCollegeById(collegeId);

        double totalCost =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        LoanResponseDTO emiResult =
                emiService.calculateEMI(
                        totalCost,
                        interestRate,
                        tenureYears
                );

        BudgetRequestDTO budgetRequest =
                new BudgetRequestDTO();

        budgetRequest.setMonthlyIncome(
                monthlyIncome);

        budgetRequest.setEmi(
                emiResult.getEmi());

        BudgetResponseDTO budgetResult =
                budgetService.checkAffordability(
                        budgetRequest);

        return new DashboardResponseDTO(
                college.getCollegeName(),
                totalCost,
                emiResult.getEmi(),
                emiResult.getTotalInterest(),
                emiResult.getTotalRepayment(),
                monthlyIncome,
                budgetResult.getEmiPercentage(),
                budgetResult.getAffordabilityStatus()
        );
    }
}