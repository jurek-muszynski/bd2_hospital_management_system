package bd2.backend.hospitalRoom;

/**
 * DTO used for creating or updating a hospital room.
 * Contains only the necessary fields that can be modified.
 */
public class HospitalRoomRequestDTO {
    private String type;
    private Integer capacity;
    private Integer floor;
    private String isOccupied;
    private Long departmentId;

    public HospitalRoomRequestDTO() {
    }

    public HospitalRoomRequestDTO(String type,
                                Integer capacity,
                                Integer floor,
                                String isOccupied,
                                Long departmentId) {
        this.type = type;
        this.capacity = capacity;
        this.floor = floor;
        this.isOccupied = isOccupied;
        this.departmentId = departmentId;
    }

    // Getters and setters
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

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}