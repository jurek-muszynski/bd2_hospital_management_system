package bd2.backend.doctor;

import bd2.backend.authority.Authority;
import bd2.backend.common.Person;
import bd2.backend.department.Department;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Doctor.class
)
@Entity
@Table(name = "doctor")
public class Doctor extends Person {

    @Id
    @SequenceGenerator(
            name = "doctor_sequence",
            sequenceName = "doctor_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "doctor_sequence"
    )
    private Long id;


    @Column(name = "specialization")
    private String specialization;

    // relacja wiele-do-jednego: wielu lekarzy może być w jednym departamencie
    @ManyToOne
    @JoinColumn(name = "department_id")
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "Id=" + id +
                ", specialization='" + specialization + '\'' +
                ", department=" + department +
                '}';
    }
}
