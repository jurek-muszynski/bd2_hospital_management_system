package bd2.backend.prescription;


import bd2.backend.doctor.Doctor;
import bd2.backend.patient.Patient;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Prescription.class)
@Entity
@Table(name = "prescription")
public class Prescription {

    @Id
    @SequenceGenerator(
            name = "prescription_sequence",
            sequenceName = "prescription_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "prescription_sequence"
    )
    private Long id;

    private String drugName;

    private String dosage;

    private LocalDate startDate;

    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    public Prescription() {
    }

    public Prescription(String drugName, String dosage, LocalDate startDate, LocalDate endDate, Doctor doctor, Patient patient) {
        this.drugName = drugName;
        this.dosage = dosage;
        this.startDate = startDate;
        this.endDate = endDate;
        this.doctor = doctor;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", drugName='" + drugName + '\'' +
                ", dosage='" + dosage + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", doctor=" + doctor +
                ", patient=" + patient +
                '}';
    }
}
