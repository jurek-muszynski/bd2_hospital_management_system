package bd2.backend.hospitalRoom;

/**
 * DTO used for returning hospital room data.
 * Contains full information about the room and its related entities.
 */
public class HospitalRoomResponseDTO {
    private Long id;
    private String type;
    private Integer capacity;
    private Integer floor;
    private DepartmentRef department;

    public HospitalRoomResponseDTO() {
    }

    public HospitalRoomResponseDTO(Long id, String type, Integer capacity, Integer floor, DepartmentRef department) {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
        this.floor = floor;
        this.department = department;
    }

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

    public DepartmentRef getDepartment() {
        return department;
    }

    public static class DepartmentRef {
        private Long id;

        public DepartmentRef() {
        }

        public DepartmentRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}