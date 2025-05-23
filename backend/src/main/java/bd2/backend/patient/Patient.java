package bd2.backend.patient;

import bd2.backend.common.Person;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "patient")
public class Patient extends Person {

    @Column(name = "medical_history_id", nullable = false)
    private Long medicalHistoryId;

    public Patient() {
        super();
    }

    public Patient(String firstName, String lastName, LocalDate dateOfBirth, String gender,
                   String email, String mobile, String address, String role,
                   Long medicalHistoryId) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
        this.medicalHistoryId = medicalHistoryId;
    }

    public Long getMedicalHistoryId() {
        return medicalHistoryId;
    }

    public void setMedicalHistoryId(Long medicalHistoryId) {
        this.medicalHistoryId = medicalHistoryId;
    }
}
