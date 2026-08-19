package com.eduloan.backend.service;

import com.eduloan.backend.dto.AffordabilityResponseDTO;
import com.eduloan.backend.dto.LoanEligibilityResponseDTO;
import com.eduloan.backend.dto.LoanResponseDTO;
import com.eduloan.backend.dto.PdfReportRequestDTO;
import com.eduloan.backend.entity.College;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class PdfReportService {

    @Autowired
    private EMIService emiService;

    @Autowired
    private AffordabilityService affordabilityService;

    @Autowired
    private LoanEligibilityService loanEligibilityService;
    public byte[] generateReport(College college) throws IOException {

        PdfReportRequestDTO request =
                new PdfReportRequestDTO();

        request.setAnnualIncome(1000000);
        request.setInterestRate(8.5);
        request.setTenureYears(5);
        request.setExistingEMI(0);

        return generateDetailedReport(
                college,
                request
        );
    }

    public byte[] generateDetailedReport(
            College college,
            PdfReportRequestDTO request)
            throws IOException {

        double totalCost =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        LoanResponseDTO emi =
                emiService.calculateEMI(
                        totalCost,
                        request.getInterestRate(),
                        request.getTenureYears()
                );

        AffordabilityResponseDTO affordability =
                affordabilityService.calculateAffordability(
                        college.getCollegeName(),
                        totalCost,
                        request.getAnnualIncome()
                );

        LoanEligibilityResponseDTO eligibility =
                loanEligibilityService.checkEligibility(
                        college.getCollegeName(),
                        totalCost,
                        request.getAnnualIncome(),
                        request.getExistingEMI()
                );

        PDDocument document = new PDDocument();

        PDPage page = new PDPage();

        document.addPage(page);

        PDPageContentStream content =
                new PDPageContentStream(document, page);

        content.beginText();

        content.setFont(PDType1Font.HELVETICA, 12);

        content.setLeading(18f);

        content.newLineAtOffset(50, 720);

        content.showText("EDU LOAN ANALYSIS REPORT");
        content.newLine();
        content.newLine();

        content.showText("COLLEGE INFORMATION");
        content.newLine();
        content.showText("College : " + college.getCollegeName());
        content.newLine();
        content.showText("State : " + college.getState());
        content.newLine();
        content.showText("City : " + college.getCity());
        content.newLine();
        content.newLine();

        content.showText("COST BREAKDOWN");
        content.newLine();
        content.showText("Tuition Fee : Rs." + college.getTuitionFee());
        content.newLine();
        content.showText("Hostel Fee : Rs." + college.getHostelFee());
        content.newLine();
        content.showText("Books Fee : Rs." + college.getBooksFee());
        content.newLine();
        content.showText("Misc Fee : Rs." + college.getMiscFee());
        content.newLine();
        content.showText("Total Cost : Rs." + totalCost);
        content.newLine();
        content.newLine();

        content.showText("LOAN ANALYSIS");
        content.newLine();
        content.showText("Interest Rate : "
                + request.getInterestRate() + "%");
        content.newLine();
        content.showText("Tenure : "
                + request.getTenureYears() + " Years");
        content.newLine();
        content.showText("EMI : Rs." + emi.getEmi());
        content.newLine();
        content.showText("Total Interest : Rs."
                + emi.getTotalInterest());
        content.newLine();
        content.showText("Total Repayment : Rs."
                + emi.getTotalRepayment());
        content.newLine();
        content.newLine();

        content.showText("AFFORDABILITY ANALYSIS");
        content.newLine();

        content.showText("Score : "
                + affordability.getAffordabilityScore());
        content.newLine();

        content.showText("Risk Level : "
                + affordability.getRiskLevel());
        content.newLine();

        content.showText("Recommendation : "
                + affordability.getRecommendation());
        content.newLine();
        content.newLine();

        content.showText("LOAN ELIGIBILITY");
        content.newLine();
        content.showText("Eligibility Score : "
                + eligibility.getEligibilityScore());
        content.newLine();
        content.showText("Loan Status : "
                + eligibility.getLoanStatus());
        content.newLine();
        content.showText("Recommended Bank : "
                + eligibility.getRecommendedBank());
        content.newLine();
        content.newLine();

        content.showText("Generated On : "
                + LocalDateTime.now());

        content.endText();

        content.close();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        document.save(output);

        document.close();

        return output.toByteArray();
    }
}