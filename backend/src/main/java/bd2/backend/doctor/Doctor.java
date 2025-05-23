package bd2.backend.doctor;

import bd2.backend.common.Person;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "doctor")
public class Doctor extends Person {

    @Column(name = "specialization")
    private String specialization;

    @Column(name = "department_id", nullable = false)
    private Long departmentId;

    public Doctor() {
        super();
    }

    public Doctor(String firstName, String lastName, LocalDate dateOfBirth, String gender,
                  String email, String mobile, String address, String role,
                  String specialization, Long departmentId) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
        this.specialization = specialization;
        this.departmentId = departmentId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}
