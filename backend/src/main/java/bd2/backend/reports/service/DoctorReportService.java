package bd2.backend.reports.service;

import bd2.backend.reports.dto.DoctorActivityReportDTO;
import bd2.backend.reports.dto.DoctorProfitReportDTO;
import bd2.backend.reports.repository.DoctorReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorReportService {

    private final DoctorReportRepository doctorReportRepository;

    @Autowired
    public DoctorReportService(DoctorReportRepository doctorReportRepository) {
        this.doctorReportRepository = doctorReportRepository;
    }

    public List<DoctorActivityReportDTO> getDoctorActivityReport(String timeWindow) {
        return doctorReportRepository.getDoctorActivityReport(timeWindow);
    }

    public List<DoctorProfitReportDTO> getDoctorProfitReport(String timeWindow) {
        return doctorReportRepository.getDoctorProfitReport(timeWindow);
    }
}