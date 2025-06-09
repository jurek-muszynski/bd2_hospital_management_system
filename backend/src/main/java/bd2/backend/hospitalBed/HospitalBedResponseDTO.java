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
    private HospitalRoomRef hospitalRoom;
    private PatientRef patient;

    public HospitalBedResponseDTO() {
    }

    public HospitalBedResponseDTO(Long id, LocalDate occupiedFromDate, LocalDate occupiedToDate,
            HospitalRoomRef hospitalRoom, PatientRef patient) {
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

    public HospitalRoomRef getHospitalRoom() {
        return hospitalRoom;
    }

    public PatientRef getPatient() {
        return patient;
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

    public static class PatientRef {
        private Long id;

        public PatientRef() {
        }

        public PatientRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}