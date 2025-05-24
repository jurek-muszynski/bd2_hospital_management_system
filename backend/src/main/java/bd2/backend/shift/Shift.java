package bd2.backend.shift;


import bd2.backend.doctor.Doctor;
import bd2.backend.patient.Patient;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "shift")
public class Shift {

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

    private LocalDate startTime;

    private LocalDate endTime;

    private Integer departmentId;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    public Shift() {
    }

    public Shift(LocalDate startTime, LocalDate endTime, Integer departmentId, Doctor doctor) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.departmentId = departmentId;
        this.doctor = doctor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDate startTime) {
        this.startTime = startTime;
    }

    public LocalDate getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    @Override
    public String toString() {
        return "Shift{" +
                "id=" + id +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", departmentId=" + departmentId +
                ", doctor=" + doctor +
                '}';
    }
}
