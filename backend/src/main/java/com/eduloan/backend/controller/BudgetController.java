package com.eduloan.backend.controller;

import com.eduloan.backend.dto.BudgetRequestDTO;
import com.eduloan.backend.dto.BudgetResponseDTO;
import com.eduloan.backend.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/budget")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @PostMapping("/check")
    public BudgetResponseDTO checkBudget(
            @RequestBody BudgetRequestDTO request) {

        return budgetService.checkAffordability(request);
    }
}