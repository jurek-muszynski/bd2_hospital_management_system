package bd2.backend.patient;

import bd2.backend.authority.Authority;
import bd2.backend.common.Person;

import bd2.backend.medicalHistory.MedicalHistory;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Patient.class
)
@Entity
@Table(name = "patient")
public class Patient extends Person {


    @Id
    @SequenceGenerator(
            name = "patient_sequence",
            sequenceName = "patient_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "patient_sequence"
    )
    private Long id;

    @OneToOne(optional = true)
    @JoinColumn(name = "medical_history_id", nullable = true)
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "Id=" + id +
                ", medicalHistory=" + medicalHistory +
                '}';
    }
}
