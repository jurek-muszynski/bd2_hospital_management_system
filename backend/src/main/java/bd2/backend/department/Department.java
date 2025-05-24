package bd2.backend.department;

import bd2.backend.doctor.Doctor;
import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "location_id", nullable = false)
    private Long locationId;

    // relacja jeden-do-jednego: każdy departament ma swojego lekarza-kierownika
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false, unique = true)
    private Doctor headDoctor;

    public Department() {}

    public Department(String name, String phoneNumber, Long locationId, Doctor headDoctor) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.locationId = locationId;
        this.headDoctor = headDoctor;
    }

    public Long getId() {
        return id;
    }
    // setter dla id zbędny (zarządzany przez JPA)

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

    public Long getLocationId() {
        return locationId;
    }
    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Doctor getHeadDoctor() {
        return headDoctor;
    }
    public void setHeadDoctor(Doctor headDoctor) {
        this.headDoctor = headDoctor;
    }
}
