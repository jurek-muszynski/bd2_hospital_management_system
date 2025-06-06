package bd2.backend.appointment;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    @Query(value = "SELECT * FROM get_patient_appointments_by_month(:patientId, :year, :month)", nativeQuery = true)
    List<Object[]> getAppointmentsByPatientAndMonthRaw(@Param("patientId") Long patientId,
                                                       @Param("year") int year,
                                                       @Param("month") int month);
}
