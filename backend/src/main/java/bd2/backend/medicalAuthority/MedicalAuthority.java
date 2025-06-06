package bd2.backend.medicalAuthority;


import bd2.backend.patient.Patient;
import bd2.backend.authority.Authority;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = MedicalAuthority.class)
@Entity
@Table(name = "medicalAuthority")
public class MedicalAuthority {

    @Id
    @SequenceGenerator(
            name = "medical_authority_sequence",
            sequenceName = "medical_authority_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "medical_authority_sequence"
    )
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "authority_id")
    private Authority authority;

    public MedicalAuthority() {
    }

    public MedicalAuthority(Patient patient, Authority authority) {
        this.patient = patient;
        this.authority = authority;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Authority getAuthority() {
        return authority;
    }

    public void setAuthority(Authority authority) {
        this.authority = authority;
    }

    @Override
    public String toString() {
        return "MedicalAuthority{" +
                "id=" + id +
                ", patient=" + patient +
                ", authority=" + authority +
                '}';
    }
}