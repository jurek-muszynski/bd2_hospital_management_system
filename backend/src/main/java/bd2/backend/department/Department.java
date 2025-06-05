package bd2.backend.department;

import bd2.backend.authority.Authority;
import bd2.backend.location.Location;
import bd2.backend.doctor.Doctor;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = Department.class
)
@Entity
@Table(name = "department")
public class Department {

    @Id
    @SequenceGenerator(
            name = "department_sequence",
            sequenceName = "department_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "department_sequence"
    )
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "phone_number")
    private String phoneNumber;

    // relacja wiele-do-jednego: wiele departamentów może być w tej samej lokalizacji
    @ManyToOne(optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    // relacja jeden-do-jednego: każdy departament ma swojego lekarza-kierownika
    @OneToOne(optional = false)
    @JoinColumn(name = "doctor_id", nullable = false, unique = true)
    private Doctor headDoctor;

    public Department() {}

    public Department(String name, String phoneNumber, Location location, Doctor headDoctor) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.location = location;
        this.headDoctor = headDoctor;
    }

    public Long getId() {
        return id;
    }
    // no setter for id

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }

    public Doctor getHeadDoctor() {
        return headDoctor;
    }
    public void setHeadDoctor(Doctor headDoctor) {
        this.headDoctor = headDoctor;
    }
}
