package bd2.backend.shift;


import bd2.backend.authority.Authority;
import bd2.backend.department.Department;
import bd2.backend.doctor.Doctor;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Shift.class)
@Entity
@Table(name = "shift")
public class Shift {

    @Id
    @SequenceGenerator(
            name = "shift_sequence",
            sequenceName = "shift_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "shift_sequence"
    )
    private Long id;

    private LocalDate date;

    private Float timeLeft;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    public Shift() {
    }

    public Shift(LocalDate date, Float timeLeft, Department department, Doctor doctor) {
        this.date = date;
        this.timeLeft = timeLeft;
        this.department = department;
        this.doctor = doctor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Float getTimeLeft() {
        return timeLeft;
    }

    public void setTimeLeft(Float timeLeft) {
        this.timeLeft = timeLeft;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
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
                ", date=" + date +
                ", timeLeft=" + timeLeft +
                ", department=" + department +
                ", doctor=" + doctor +
                '}';
    }
}
