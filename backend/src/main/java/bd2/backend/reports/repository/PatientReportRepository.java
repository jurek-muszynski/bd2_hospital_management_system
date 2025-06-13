package bd2.backend.reports.repository;

import bd2.backend.reports.dto.PatientServiceReportDTO;
import bd2.backend.reports.dto.PatientBillingReportDTO;
import bd2.backend.reports.entity.PatientReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PatientReportRepository extends JpaRepository<PatientReport, Long> {

    @Query(value = "SELECT * FROM report_patient_services(:timeWindow)", nativeQuery = true)
    List<PatientServiceReportDTO> getPatientServiceReport(@Param("timeWindow") String timeWindow);

    @Query(value = "SELECT * FROM report_patient_billing(CAST(:timeWindow AS TEXT))", nativeQuery = true)
    List<PatientBillingReportDTO> getPatientBillingReport(@Param("timeWindow") String timeWindow);
}