package com.eduloan.backend.controller;

import com.eduloan.backend.dto.LoanRequestDTO;
import com.eduloan.backend.dto.LoanResponseDTO;
import com.eduloan.backend.service.EMIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emi")
public class EMIController {

    @Autowired
    private EMIService emiService;

    @PostMapping("/calculate")
    public LoanResponseDTO calculateEMI(
            @RequestBody LoanRequestDTO request) {

        return emiService.calculateEMI(request);
    }
}