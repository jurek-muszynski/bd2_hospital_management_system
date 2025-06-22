package bd2.backend.prescription;

import java.time.LocalDate;

/**
 * DTO used for returning prescription data.
 * Contains essential information about the prescription and its related entities.
 */
public class PrescriptionResponseDTO {
    private Long id;
    private String drugName;
    private String dosage;
    private LocalDate startDate;
    private LocalDate endDate;
    private DoctorRef doctor;
    private PatientRef patient;

    public PrescriptionResponseDTO() {
    }

    public PrescriptionResponseDTO(Long id, String drugName, String dosage, LocalDate startDate, LocalDate endDate,
            DoctorRef doctor, PatientRef patient) {
        this.id = id;
        this.drugName = drugName;
        this.dosage = dosage;
        this.startDate = startDate;
        this.endDate = endDate;
        this.doctor = doctor;
        this.patient = patient;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public String getDrugName() {
        return drugName;
    }

    public String getDosage() {
        return dosage;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public DoctorRef getDoctor() {
        return doctor;
    }

    public PatientRef getPatient() {
        return patient;
    }

    public static class DoctorRef {
        private Long id;

        public DoctorRef() {
        }

        public DoctorRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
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