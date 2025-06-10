package bd2.backend.labTest;

import java.time.LocalDate;

/**
 * DTO used for returning lab test data.
 * Contains essential information about the lab test and its related entities.
 */
public class LabTestResponseDTO {
    private Long id;
    private String testType;
    private LocalDate dateRequested;
    private LocalDate resultDate;
    private String result;
    private Character status;
    private DoctorRef doctor;
    private MedicalHistoryRef medicalHistory;

    public LabTestResponseDTO() {
    }

    public LabTestResponseDTO(Long id, String testType, LocalDate dateRequested, LocalDate resultDate,
            String result, Character status, DoctorRef doctor, MedicalHistoryRef medicalHistory) {
        this.id = id;
        this.testType = testType;
        this.dateRequested = dateRequested;
        this.resultDate = resultDate;
        this.result = result;
        this.status = status;
        this.doctor = doctor;
        this.medicalHistory = medicalHistory;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public String getTestType() {
        return testType;
    }

    public LocalDate getDateRequested() {
        return dateRequested;
    }

    public LocalDate getResultDate() {
        return resultDate;
    }

    public String getResult() {
        return result;
    }

    public Character getStatus() {
        return status;
    }

    public DoctorRef getDoctor() {
        return doctor;
    }

    public MedicalHistoryRef getMedicalHistory() {
        return medicalHistory;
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

    public static class MedicalHistoryRef {
        private Long id;

        public MedicalHistoryRef() {
        }

        public MedicalHistoryRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}