// src/main/java/bd2/backend/hospitalbed/HospitalBed.java
package bd2.backend.hospitalBed;

import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.patient.Patient;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = HospitalBed.class)
@Entity
@Table(name = "hospital_bed")
public class HospitalBed {

    @Id
    @SequenceGenerator(
            name = "hospitalBed_sequence",
            sequenceName = "hospitalBed_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "hospitalBed_sequence"
    )
    private Long id;

    @Column(name = "is_occupied", length = 1)
    private String isOccupied;

    @Column(name = "occupied_from_date")
    private LocalDate occupiedFromDate;

    @Column(name = "occupied_to_date")
    private LocalDate occupiedToDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hospital_room_id", nullable = false)
    private HospitalRoom hospitalRoom;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    public HospitalBed() {}

    public HospitalBed(String isOccupied,
                       LocalDate occupiedFromDate,
                       LocalDate occupiedToDate,
                       HospitalRoom hospitalRoom,
                       Patient patient) {
        this.isOccupied = isOccupied;
        this.occupiedFromDate = occupiedFromDate;
        this.occupiedToDate = occupiedToDate;
        this.hospitalRoom = hospitalRoom;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public String getIsOccupied() {
        return isOccupied;
    }
    public void setIsOccupied(String isOccupied) {
        this.isOccupied = isOccupied;
    }

    public LocalDate getOccupiedFromDate() {
        return occupiedFromDate;
    }
    public void setOccupiedFromDate(LocalDate occupiedFromDate) {
        this.occupiedFromDate = occupiedFromDate;
    }

    public LocalDate getOccupiedToDate() {
        return occupiedToDate;
    }
    public void setOccupiedToDate(LocalDate occupiedToDate) {
        this.occupiedToDate = occupiedToDate;
    }

    public HospitalRoom getHospitalRoom() {
        return hospitalRoom;
    }
    public void setHospitalRoom(HospitalRoom hospitalRoom) {
        this.hospitalRoom = hospitalRoom;
    }

    public Patient getPatient() {
        return patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
