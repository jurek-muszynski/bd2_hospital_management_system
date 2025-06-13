package bd2.backend.reports.controller;

import bd2.backend.reports.dto.DoctorActivityReportDTO;
import bd2.backend.reports.dto.DoctorProfitReportDTO;
import bd2.backend.reports.service.DoctorReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctor-reports")
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorReportController {

    private final DoctorReportService doctorReportService;

    @Autowired
    public DoctorReportController(DoctorReportService doctorReportService) {
        this.doctorReportService = doctorReportService;
    }

    @GetMapping("/activity")
    public ResponseEntity<List<DoctorActivityReportDTO>> getDoctorActivityReport(
            @RequestParam(defaultValue = "all_time") String timeWindow) {
        return ResponseEntity.ok(doctorReportService.getDoctorActivityReport(timeWindow));
    }

    @GetMapping("/profit")
    public ResponseEntity<List<DoctorProfitReportDTO>> getDoctorProfitReport(
            @RequestParam(defaultValue = "all_time") String timeWindow) {
        return ResponseEntity.ok(doctorReportService.getDoctorProfitReport(timeWindow));
    }
}