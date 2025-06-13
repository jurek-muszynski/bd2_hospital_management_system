package bd2.backend.reports.service;

import bd2.backend.reports.dto.PatientServiceReportDTO;
import bd2.backend.reports.dto.PatientBillingReportDTO;
import bd2.backend.reports.repository.PatientReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientReportService {

    private final PatientReportRepository patientReportRepository;

    @Autowired
    public PatientReportService(PatientReportRepository patientReportRepository) {
        this.patientReportRepository = patientReportRepository;
    }

    public List<PatientServiceReportDTO> getPatientServiceReport(String timeWindow) {
        return patientReportRepository.getPatientServiceReport(timeWindow);
    }

    public List<PatientBillingReportDTO> getPatientBillingReport(String timeWindow) {
        return patientReportRepository.getPatientBillingReport(timeWindow);
    }
}