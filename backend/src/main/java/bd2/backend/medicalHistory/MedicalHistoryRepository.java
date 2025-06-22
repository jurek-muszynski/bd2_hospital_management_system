package bd2.backend.medicalHistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MedicalHistoryRepository extends JpaRepository<MedicalHistory, Long> {

    /**
     * Finds a MedicalHistory by the associated Patient's ID.
     *
     * @param patientId the ID of the Patient
     * @return an Optional containing the MedicalHistory if found, or empty if not found
     */
    @Query("SELECT mh FROM MedicalHistory mh WHERE mh.patient.id = :patientId")
    Optional<MedicalHistory> findByPatientId(Long patientId);
}
