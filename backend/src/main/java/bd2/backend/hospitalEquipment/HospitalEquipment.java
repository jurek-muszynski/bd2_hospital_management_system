// src/main/java/bd2/backend/hospitalequipment/HospitalEquipment.java
package bd2.backend.hospitalEquipment;

import bd2.backend.hospitalRoom.HospitalRoom;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = HospitalEquipment.class)
@Entity
@Table(name = "hospital_equipment")
public class HospitalEquipment {

    @Id
    @SequenceGenerator(
            name = "hospitalEquipment_sequence",
            sequenceName = "hospitalEquipment_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "hospitalEquipment_sequence"
    )
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "type")
    private String type;

    @Column(name = "is_used", length = 1)
    private String isUsed;

    @Column(name = "description", length = 4000)
    private String description;

    @Column(name = "last_maintenance_date")
    private LocalDate lastMaintenanceDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hospital_room_id", nullable = false)
    private HospitalRoom hospitalRoom;

    public HospitalEquipment() {}

    public HospitalEquipment(String name,
                             String type,
                             String isUsed,
                             String description,
                             LocalDate lastMaintenanceDate,
                             HospitalRoom hospitalRoom) {
        this.name = name;
        this.type = type;
        this.isUsed = isUsed;
        this.description = description;
        this.lastMaintenanceDate = lastMaintenanceDate;
        this.hospitalRoom = hospitalRoom;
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

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getIsUsed() {
        return isUsed;
    }
    public void setIsUsed(String isUsed) {
        this.isUsed = isUsed;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public HospitalRoom getHospitalRoom() {
        return hospitalRoom;
    }
    public void setHospitalRoom(HospitalRoom hospitalRoom) {
        this.hospitalRoom = hospitalRoom;
    }
}
