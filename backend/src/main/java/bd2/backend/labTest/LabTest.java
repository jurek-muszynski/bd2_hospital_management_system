package bd2.backend.labTest;


import bd2.backend.doctor.Doctor;
import bd2.backend.medicalHistory.MedicalHistory;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = LabTest.class)
@Entity
@Table(name = "labTest")
public class LabTest {

    @Id
    @SequenceGenerator(
            name = "lab_test_sequence",
            sequenceName = "lab_test_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "lab_test_sequence"
    )
    private Long id;

    private String testType;

    private LocalDate dateRequested;

    private LocalDate resultDate;

    private String result;

    private Character status;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "medical_history_id")
    private MedicalHistory medicalHistory;

    public LabTest() {
    }

    public LabTest(String testType, LocalDate dateRequested, LocalDate resultDate, String result, Character status, Doctor doctor, MedicalHistory medicalHistory) {
        this.testType = testType;
        this.dateRequested = dateRequested;
        this.resultDate = resultDate;
        this.result = result;
        this.status = status;
        this.doctor = doctor;
        this.medicalHistory = medicalHistory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTestType() {
        return testType;
    }

    public void setTestType(String testType) {
        this.testType = testType;
    }

    public LocalDate getDateRequested() {
        return dateRequested;
    }

    public void setDateRequested(LocalDate dateRequested) {
        this.dateRequested = dateRequested;
    }

    public LocalDate getResultDate() {
        return resultDate;
    }

    public void setResultDate(LocalDate resultDate) {
        this.resultDate = resultDate;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Character getStatus() {
        return status;
    }

    public void setStatus(Character status) {
        this.status = status;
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
        return "LabTest{" +
                "id=" + id +
                ", testType='" + testType + '\'' +
                ", dateRequested=" + dateRequested +
                ", resultDate=" + resultDate +
                ", result='" + result + '\'' +
                ", status=" + status +
                ", doctor=" + doctor +
                ", medicalHistory=" + medicalHistory +
                '}';
    }
}
