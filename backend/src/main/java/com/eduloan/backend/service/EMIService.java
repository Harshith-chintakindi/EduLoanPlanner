package com.eduloan.backend.service;

import com.eduloan.backend.dto.LoanRequestDTO;
import com.eduloan.backend.dto.LoanResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class EMIService {

    public LoanResponseDTO calculateEMI(LoanRequestDTO request) {

        double principal = request.getPrincipal();

        double monthlyRate =
                request.getInterestRate() / (12 * 100);

        int months =
                request.getTenureYears() * 12;

        double emi =
                (principal * monthlyRate *
                        Math.pow(1 + monthlyRate, months))
                        /
                        (Math.pow(1 + monthlyRate, months) - 1);

        double totalRepayment = emi * months;

        double totalInterest =
                totalRepayment - principal;

        return new LoanResponseDTO(
                Math.round(emi),
                Math.round(totalInterest),
                Math.round(totalRepayment)
        );
    }

    public LoanResponseDTO calculateEMI(
            double principal,
            double interestRate,
            int tenureYears) {

        double monthlyRate =
                interestRate / (12 * 100);

        int months =
                tenureYears * 12;

        double emi =
                (principal * monthlyRate *
                        Math.pow(1 + monthlyRate, months))
                        /
                        (Math.pow(1 + monthlyRate, months) - 1);

        double totalRepayment =
                emi * months;

        double totalInterest =
                totalRepayment - principal;

        return new LoanResponseDTO(
                Math.round(emi),
                Math.round(totalInterest),
                Math.round(totalRepayment)
        );
    }
}