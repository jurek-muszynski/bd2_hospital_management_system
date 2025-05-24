package bd2.backend.authority;

import bd2.backend.common.Person;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "authority")
public class Authority extends Person {

    public Authority() {
        super();
    }

    public Authority(String firstName, String lastName, java.time.LocalDate dateOfBirth, String gender,
                     String email, String mobile, String address, String role) {
        super(firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
    }
}
