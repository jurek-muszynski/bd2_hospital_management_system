package bd2.backend.reports.controller;

import bd2.backend.reports.dto.PatientServiceReportDTO;
import bd2.backend.reports.dto.PatientBillingReportDTO;
import bd2.backend.reports.service.PatientReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patient-reports")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientReportController {

    private final PatientReportService patientReportService;

    @Autowired
    public PatientReportController(PatientReportService patientReportService) {
        this.patientReportService = patientReportService;
    }

    @GetMapping("/services")
    public ResponseEntity<List<PatientServiceReportDTO>> getPatientServiceReport(
            @RequestParam(defaultValue = "all_time") String timeWindow) {
        return ResponseEntity.ok(patientReportService.getPatientServiceReport(timeWindow));
    }

    @GetMapping("/bills")
    public ResponseEntity<List<PatientBillingReportDTO>> getPatientBillingReport(
            @RequestParam(defaultValue = "all_time") String timeWindow) {
        return ResponseEntity.ok(patientReportService.getPatientBillingReport(timeWindow));
    }
}