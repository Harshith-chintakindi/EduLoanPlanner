package com.eduloan.backend.controller;

import com.eduloan.backend.dto.CollegeCostResponseDTO;
import com.eduloan.backend.dto.CollegeDetailsResponseDTO;
import com.eduloan.backend.dto.CollegeEMIResponseDTO;
import com.eduloan.backend.dto.LoanOfferDTO;
import com.eduloan.backend.dto.LoanResponseDTO;
import com.eduloan.backend.entity.College;
import com.eduloan.backend.service.CollegeService;
import com.eduloan.backend.service.EMIService;
import com.eduloan.backend.service.LoanComparisonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.eduloan.backend.dto.AffordabilityResponseDTO;
import com.eduloan.backend.service.AffordabilityService;
import com.eduloan.backend.dto.ComparisonResponseDTO;
import com.eduloan.backend.dto.CollegeComparisonResultDTO;
import com.eduloan.backend.service.CollegeComparisonService;
import com.eduloan.backend.dto.EnhancedComparisonResultDTO;
import com.eduloan.backend.service.EnhancedComparisonService;
import com.eduloan.backend.dto.LoanEligibilityResponseDTO;
import com.eduloan.backend.service.LoanEligibilityService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.eduloan.backend.service.PdfReportService;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    @Autowired
    private EMIService emiService;

    @Autowired
    private LoanComparisonService loanComparisonService;
    @Autowired
    private AffordabilityService affordabilityService;

    @Autowired
    private CollegeComparisonService collegeComparisonService;

    @Autowired
    private EnhancedComparisonService enhancedComparisonService;
    @Autowired
    private LoanEligibilityService loanEligibilityService;

    @Autowired
    private PdfReportService pdfReportService;

    @PostMapping
    public College addCollege(
            @Valid @RequestBody College college) {

        return collegeService.saveCollege(college);
    }

    @GetMapping
    public List<College> getAllColleges() {
        return collegeService.getAllColleges();
    }

    @GetMapping("/{id}")
    public CollegeCostResponseDTO getCollegeCost(@PathVariable Long id) {

        College college = collegeService.getCollegeById(id);

        double totalCost =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        return new CollegeCostResponseDTO(
                college.getCollegeName(),
                college.getTuitionFee(),
                college.getHostelFee(),
                college.getBooksFee(),
                college.getMiscFee(),
                totalCost
        );
    }

    @GetMapping("/{id}/details")
    public CollegeDetailsResponseDTO getCollegeDetails(
            @PathVariable Long id) {

        College college =
                collegeService.getCollegeById(id);

        double totalCost =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        return new CollegeDetailsResponseDTO(
                college.getCollegeName(),
                college.getState(),
                college.getCity(),
                college.getTuitionFee(),
                college.getHostelFee(),
                college.getBooksFee(),
                college.getMiscFee(),
                totalCost
        );
    }

    @GetMapping("/{id}/emi")
    public CollegeEMIResponseDTO calculateCollegeEMI(
            @PathVariable Long id,
            @RequestParam double interestRate,
            @RequestParam int tenureYears) {

        College college = collegeService.getCollegeById(id);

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

        return new CollegeEMIResponseDTO(
                college.getCollegeName(),
                totalCost,
                emiResult.getEmi(),
                emiResult.getTotalInterest(),
                emiResult.getTotalRepayment()
        );
    }

    @GetMapping("/{id}/loan-offers")
    public List<LoanOfferDTO> compareLoanOffers(
            @PathVariable Long id,
            @RequestParam int tenureYears) {

        College college =
                collegeService.getCollegeById(id);

        double totalCost =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        return loanComparisonService.compareLoans(
                totalCost,
                tenureYears
        );
    }

    @GetMapping("/states")
    public List<String> getStates() {

        return List.of(
                "Tamil Nadu",
                "Karnataka",
                "Kerala",
                "Telangana",
                "Andhra Pradesh",
                "Maharashtra",
                "Punjab"
        );
    }

    @GetMapping("/state/{state}")
    public List<College> getCollegesByState(
            @PathVariable String state) {

        return collegeService.getCollegesByState(state);
    }

    @GetMapping("/state/{state}/letter/{letter}")
    public List<College> getCollegesByStateAndLetter(
            @PathVariable String state,
            @PathVariable String letter) {

        return collegeService.getCollegesByStateAndLetter(
                state,
                letter
        );
    }

    @GetMapping("/search")
    public List<College> searchColleges(
            @RequestParam String keyword) {

        return collegeService.searchColleges(
                keyword
        );
    }
    @GetMapping("/{id}/affordability")
    public AffordabilityResponseDTO getAffordabilityScore(
            @PathVariable Long id,
            @RequestParam double annualIncome) {

        College college =
                collegeService.getCollegeById(id);

        double totalCost =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        return affordabilityService.calculateAffordability(
                college.getCollegeName(),
                totalCost,
                annualIncome
        );
    }
    @GetMapping("/compare")
    public CollegeComparisonResultDTO compareColleges(
            @RequestParam List<Long> ids) {

        return collegeComparisonService
                .compareColleges(ids);
    }
    @GetMapping("/advanced-compare")
    public EnhancedComparisonResultDTO advancedCompare(
            @RequestParam List<Long> ids,
            @RequestParam double annualIncome,
            @RequestParam double interestRate,
            @RequestParam int tenureYears) {

        return enhancedComparisonService.compareColleges(
                ids,
                annualIncome,
                interestRate,
                tenureYears
        );
    }
    @GetMapping("/{id}/loan-eligibility")
    public LoanEligibilityResponseDTO checkLoanEligibility(
            @PathVariable Long id,
            @RequestParam double annualIncome,
            @RequestParam double existingEMI) {

        College college =
                collegeService.getCollegeById(id);

        double requiredLoanAmount =
                college.getTuitionFee()
                        + college.getHostelFee()
                        + college.getBooksFee()
                        + college.getMiscFee();

        return loanEligibilityService.checkEligibility(
                college.getCollegeName(),
                requiredLoanAmount,
                annualIncome,
                existingEMI
        );
    }
    @GetMapping("/{id}/report")
    public ResponseEntity<byte[]> downloadReport(
            @PathVariable Long id) throws Exception {

        College college =
                collegeService.getCollegeById(id);

        byte[] pdf =
                pdfReportService.generateReport(college);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=EduLoanReport.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @PutMapping("/{id}")
    public College updateCollege(
            @PathVariable Long id,
            @Valid @RequestBody College updatedCollege) {

        College college =
                collegeService.getCollegeById(id);

        college.setCollegeName(
                updatedCollege.getCollegeName());

        college.setState(
                updatedCollege.getState());

        college.setCity(
                updatedCollege.getCity());

        college.setTuitionFee(
                updatedCollege.getTuitionFee());

        college.setHostelFee(
                updatedCollege.getHostelFee());

        college.setBooksFee(
                updatedCollege.getBooksFee());

        college.setMiscFee(
                updatedCollege.getMiscFee());

        return collegeService.saveCollege(college);
    }

    @DeleteMapping("/{id}")
    public String deleteCollege(
            @PathVariable Long id) {

        collegeService.deleteCollege(id);

        return "College Deleted Successfully";
    }
    @GetMapping("/paginated")
    public Page<College> getCollegesPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return collegeService.getCollegesPaginated(
                page,
                size
        );
    }
}