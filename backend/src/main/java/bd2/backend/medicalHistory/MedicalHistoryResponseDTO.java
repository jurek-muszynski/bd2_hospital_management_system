package bd2.backend.medicalHistory;

import java.time.LocalDate;

/**
 * DTO used for returning medical history data.
 * Contains essential information about the medical history and its related entities.
 */
public class MedicalHistoryResponseDTO {
    private Long id;
    private LocalDate startDate;
    private PatientRef patient;

    public MedicalHistoryResponseDTO() {
    }

    public MedicalHistoryResponseDTO(Long id, LocalDate startDate, PatientRef patient) {
        this.id = id;
        this.startDate = startDate;
        this.patient = patient;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public PatientRef getPatient() {
        return patient;
    }

    public static class PatientRef {
        private Long id;

        public PatientRef() {
        }

        public PatientRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}