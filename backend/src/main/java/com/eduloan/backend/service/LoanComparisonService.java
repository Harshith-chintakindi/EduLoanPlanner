package com.eduloan.backend.service;

import com.eduloan.backend.dto.LoanOfferDTO;
import com.eduloan.backend.dto.LoanResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoanComparisonService {

    @Autowired
    private EMIService emiService;

    public List<LoanOfferDTO> compareLoans(
            double principal,
            int tenureYears) {

        List<LoanOfferDTO> offers =
                new ArrayList<>();

        addOffer(
                offers,
                "SBI",
                8.5,
                principal,
                tenureYears
        );

        addOffer(
                offers,
                "HDFC",
                9.2,
                principal,
                tenureYears
        );

        addOffer(
                offers,
                "ICICI",
                9.8,
                principal,
                tenureYears
        );

        addOffer(
                offers,
                "Axis Bank",
                10.1,
                principal,
                tenureYears
        );

        return offers;
    }

    private void addOffer(
            List<LoanOfferDTO> offers,
            String bankName,
            double interestRate,
            double principal,
            int tenureYears) {

        LoanResponseDTO result =
                emiService.calculateEMI(
                        principal,
                        interestRate,
                        tenureYears
                );

        offers.add(
                new LoanOfferDTO(
                        bankName,
                        interestRate,
                        result.getEmi(),
                        result.getTotalInterest(),
                        result.getTotalRepayment()
                )
        );
    }
}