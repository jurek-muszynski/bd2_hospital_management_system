package bd2.backend.hospitalRoom;

/**
 * DTO used for returning hospital room data.
 * Contains full information about the room and its department.
 */
public class HospitalRoomResponseDTO {
    private Long id;
    private String type;
    private Integer capacity;
    private Integer floor;
    private String isOccupied;
    private DepartmentShortInfo department;

    public HospitalRoomResponseDTO(Long id,
                                 String type,
                                 Integer capacity,
                                 Integer floor,
                                 String isOccupied,
                                 DepartmentShortInfo department) {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
        this.floor = floor;
        this.isOccupied = isOccupied;
        this.department = department;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getFloor() {
        return floor;
    }

    public String getIsOccupied() {
        return isOccupied;
    }

    public DepartmentShortInfo getDepartment() {
        return department;
    }

    // Nested static class for department short info
    public static class DepartmentShortInfo {
        private Long id;
        private String name;

        public DepartmentShortInfo(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }
}