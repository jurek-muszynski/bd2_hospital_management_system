package bd2.backend.reports.repository;

import bd2.backend.reports.dto.DoctorActivityReportDTO;
import bd2.backend.reports.dto.DoctorProfitReportDTO;
import bd2.backend.reports.entity.DoctorReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DoctorReportRepository extends JpaRepository<DoctorReport, Long> {

    @Query(value = "SELECT * FROM report_doctor_activities(:timeWindow)", nativeQuery = true)
    List<DoctorActivityReportDTO> getDoctorActivityReport(@Param("timeWindow") String timeWindow);

    @Query(value = "SELECT * FROM report_doctor_profit(CAST(:timeWindow AS TEXT))", nativeQuery = true)
    List<DoctorProfitReportDTO> getDoctorProfitReport(@Param("timeWindow") String timeWindow);
}