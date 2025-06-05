package bd2.backend.patient;

import bd2.backend.common.Person;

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


    public Patient() {
        super();
    }

    public Patient(String firstName, String lastName, LocalDate dateOfBirth, String gender,
                   String email, String mobile, String address) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address);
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
                '}';
    }
}
