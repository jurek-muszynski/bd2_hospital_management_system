package bd2.backend.medicalDocument;


import bd2.backend.doctor.Doctor;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.patient.Patient;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = MedicalDocument.class)
@Entity
@Table(name = "medicalDocument")
public class MedicalDocument {

    @Id
    @SequenceGenerator(
            name = "medical_document_sequence",
            sequenceName = "medical_document_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "medical_document_sequence"
    )
    private Long id;

    private String type;

    private String content;

    private LocalDate uploadDate;

    private LocalDate expiryDate;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "medical_history_id")
    private MedicalHistory medicalHistory;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    public MedicalDocument() {
    }

    public MedicalDocument(String type, String content, LocalDate uploadDate, LocalDate expiryDate, Patient patient, MedicalHistory medicalHistory, Doctor doctor) {
        this.type = type;
        this.content = content;
        this.uploadDate = uploadDate;
        this.expiryDate = expiryDate;
        this.patient = patient;
        this.medicalHistory = medicalHistory;
        this.doctor = doctor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDate getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(LocalDate uploadDate) {
        this.uploadDate = uploadDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public MedicalHistory getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(MedicalHistory medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    @Override
    public String toString() {
        return "MedicalDocument{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", content='" + content + '\'' +
                ", uploadDate=" + uploadDate +
                ", expiryDate=" + expiryDate +
                ", patient=" + patient +
                ", medicalHistory=" + medicalHistory +
                ", doctor=" + doctor +
                '}';
    }
}
