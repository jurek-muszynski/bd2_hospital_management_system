package bd2.backend.hospitalEquipment;

import java.time.LocalDate;

/**
 * DTO used for returning hospital equipment data.
 * Contains full information about the equipment and its related entities.
 */
public class HospitalEquipmentResponseDTO {
    private Long id;
    private String name;
    private String type;
    private String isUsed;
    private String description;
    private LocalDate lastMaintenanceDate;
    private HospitalRoomShortInfo hospitalRoom;

    public HospitalEquipmentResponseDTO() {
    }

    public HospitalEquipmentResponseDTO(Long id, String name, String type, String isUsed,
            String description, LocalDate lastMaintenanceDate, HospitalRoomShortInfo hospitalRoom) {
        this.id = id;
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

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getIsUsed() {
        return isUsed;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public HospitalRoomShortInfo getHospitalRoom() {
        return hospitalRoom;
    }

    // Nested static class for short info
    public static class HospitalRoomShortInfo {
        private Long id;
        private String type;
        private Integer floor;

        public HospitalRoomShortInfo() {
        }

        public HospitalRoomShortInfo(Long id, String type, Integer floor) {
            this.id = id;
            this.type = type;
            this.floor = floor;
        }

        public Long getId() {
            return id;
        }

        public String getType() {
            return type;
        }

        public Integer getFloor() {
            return floor;
        }
    }
}