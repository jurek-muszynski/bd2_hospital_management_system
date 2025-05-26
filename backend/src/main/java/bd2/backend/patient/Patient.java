package bd2.backend.patient;

import bd2.backend.common.Person;

import bd2.backend.medicalHistory.MedicalHistory;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Table(name = "patient")
public class Patient extends Person {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medical_history_id", nullable = false)
    private MedicalHistory medicalHistory;

    public Patient() {
        super();
    }

    public Patient(String firstName, String lastName, LocalDate dateOfBirth, String gender,
                   String email, String mobile, String address, String role,
                   MedicalHistory medicalHistory) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
        this.medicalHistory = medicalHistory;
    }

    public MedicalHistory getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(MedicalHistory medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
}
