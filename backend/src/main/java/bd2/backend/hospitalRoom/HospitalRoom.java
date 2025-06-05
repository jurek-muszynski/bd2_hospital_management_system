// src/main/java/bd2/backend/hospitalroom/HospitalRoom.java
package bd2.backend.hospitalRoom;

import bd2.backend.department.Department;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = HospitalRoom.class)
@Entity
@Table(name = "hospital_room")
public class HospitalRoom {

    @Id
    @SequenceGenerator(
            name = "hospitalRoom_sequence",
            sequenceName = "hospitalRoom_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "hospitalRoom_sequence"
    )
    private Long id;

    @Column(name = "type")
    private String type;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "floor")
    private Integer floor;

    @Column(name = "is_occupied", length = 1)
    private String isOccupied;

    @ManyToOne(optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    public HospitalRoom() {}

    public HospitalRoom(String type,
                        Integer capacity,
                        Integer floor,
                        String isOccupied,
                        Department department) {
        this.type = type;
        this.capacity = capacity;
        this.floor = floor;
        this.isOccupied = isOccupied;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public Integer getCapacity() {
        return capacity;
    }
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getFloor() {
        return floor;
    }
    public void setFloor(Integer floor) {
        this.floor = floor;
    }

    public String getIsOccupied() {
        return isOccupied;
    }
    public void setIsOccupied(String isOccupied) {
        this.isOccupied = isOccupied;
    }

    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
}
