package bd2.backend.diagnosis;


import bd2.backend.doctor.Doctor;
import bd2.backend.medicalHistory.MedicalHistory;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Diagnosis.class)
@Entity
@Table(name = "diagnosis")
public class Diagnosis {

    @Id
    @SequenceGenerator(
            name = "diagnosis_sequence",
            sequenceName = "diagnosis_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "diagnosis_sequence"
    )
    private Long id;

    private String description;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "medical_history_id")
    private MedicalHistory medicalHistory;

    public Diagnosis() {
    }

    public Diagnosis(String description, Doctor doctor, MedicalHistory medicalHistory) {
        this.description = description;
        this.doctor = doctor;
        this.medicalHistory = medicalHistory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public MedicalHistory getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(MedicalHistory medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    @Override
    public String toString() {
        return "Diagnosis{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", doctor=" + doctor +
                ", medicalHistory=" + medicalHistory +
                '}';
    }
}
