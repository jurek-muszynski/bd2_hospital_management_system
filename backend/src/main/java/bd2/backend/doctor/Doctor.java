package bd2.backend.doctor;

import bd2.backend.common.Person;
import bd2.backend.department.Department;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Table(name = "doctor")
public class Doctor extends Person {

    @Column(name = "specialization")
    private String specialization;

    // relacja wiele-do-jednego: wielu lekarzy może być w jednym departamencie
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    public Doctor() {
        super();
    }

    public Doctor(String firstName, String lastName, LocalDate dateOfBirth, String gender,
                  String email, String mobile, String address, String role,
                  String specialization, Department department) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
        this.specialization = specialization;
        this.department = department;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
