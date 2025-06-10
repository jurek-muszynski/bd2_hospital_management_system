package bd2.backend.medicalDocument;

import java.time.LocalDate;

/**
 * DTO used for returning medical document data.
 * Contains essential information about the document and its related entities.
 */
public class MedicalDocumentResponseDTO {
    private Long id;
    private String type;
    private String content;
    private LocalDate uploadDate;
    private LocalDate expiryDate;
    private MedicalHistoryRef medicalHistory;
    private DoctorRef doctor;

    public MedicalDocumentResponseDTO() {
    }

    public MedicalDocumentResponseDTO(Long id, String type, String content, LocalDate uploadDate, LocalDate expiryDate,
            MedicalHistoryRef medicalHistory, DoctorRef doctor) {
        this.id = id;
        this.type = type;
        this.content = content;
        this.uploadDate = uploadDate;
        this.expiryDate = expiryDate;
        this.medicalHistory = medicalHistory;
        this.doctor = doctor;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getContent() {
        return content;
    }

    public LocalDate getUploadDate() {
        return uploadDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public MedicalHistoryRef getMedicalHistory() {
        return medicalHistory;
    }

    public DoctorRef getDoctor() {
        return doctor;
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
}