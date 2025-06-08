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
    private HospitalRoomRef hospitalRoom;

    public HospitalEquipmentResponseDTO() {
    }

    public HospitalEquipmentResponseDTO(Long id, String name, String type, String isUsed,
            String description, LocalDate lastMaintenanceDate, HospitalRoomRef hospitalRoom) {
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

    public HospitalRoomRef getHospitalRoom() {
        return hospitalRoom;
    }

    public static class HospitalRoomRef {
        private Long id;

        public HospitalRoomRef() {
        }

        public HospitalRoomRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}