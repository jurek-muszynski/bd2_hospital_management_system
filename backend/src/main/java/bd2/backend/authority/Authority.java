package bd2.backend.authority;

import bd2.backend.appointment.Appointment;
import bd2.backend.common.Person;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Authority.class)
@Entity
@Table(name = "authority")
public class Authority extends Person {

    @Id
    @SequenceGenerator(
            name = "authority_sequence",
            sequenceName = "authority_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "authority_sequence"
    )
    private Long id;

    public Authority() {
        super();
    }

    public Authority(String firstName, String lastName, java.time.LocalDate dateOfBirth, String gender,
                     String email, String mobile, String address, String role) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Authority{" +
                "Id=" + id +
                '}';
    }
}
