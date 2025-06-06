package bd2.backend.hospitalBed;

import java.time.LocalDate;

/**
 * DTO used for returning hospital bed data.
 * Contains full information about the bed and its related entities.
 */
public class HospitalBedResponseDTO {
    private Long id;
    private LocalDate occupiedFromDate;
    private LocalDate occupiedToDate;
    private HospitalRoomShortInfo hospitalRoom;
    private PatientShortInfo patient;

    public HospitalBedResponseDTO() {
    }

    public HospitalBedResponseDTO(Long id, LocalDate occupiedFromDate, LocalDate occupiedToDate, HospitalRoomShortInfo hospitalRoom, PatientShortInfo patient) {
        this.id = id;
        this.occupiedFromDate = occupiedFromDate;
        this.occupiedToDate = occupiedToDate;
        this.hospitalRoom = hospitalRoom;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getOccupiedFromDate() {
        return occupiedFromDate;
    }

    public LocalDate getOccupiedToDate() {
        return occupiedToDate;
    }

    public HospitalRoomShortInfo getHospitalRoom() {
        return hospitalRoom;
    }

    public PatientShortInfo getPatient() {
        return patient;
    }

    // Nested static classes for short info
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

    public static class PatientShortInfo {
        private Long id;
        private String firstName;
        private String lastName;

        public PatientShortInfo() {
        }

        public PatientShortInfo(Long id, String firstName, String lastName) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public Long getId() {
            return id;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }
    }
}