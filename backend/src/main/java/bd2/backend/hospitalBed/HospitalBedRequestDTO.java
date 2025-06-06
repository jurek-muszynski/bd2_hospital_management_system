package bd2.backend.hospitalBed;

import java.time.LocalDate;

/**
 * DTO used for creating or updating a hospital bed.
 * Contains only the necessary fields that can be modified.
 */
public class HospitalBedRequestDTO {
    private LocalDate occupiedFromDate;
    private LocalDate occupiedToDate;
    private Long hospitalRoomId;
    private Long patientId;

    public HospitalBedRequestDTO() {
    }

    public HospitalBedRequestDTO(LocalDate occupiedFromDate, LocalDate occupiedToDate, Long hospitalRoomId, Long patientId) {
        this.occupiedFromDate = occupiedFromDate;
        this.occupiedToDate = occupiedToDate;
        this.hospitalRoomId = hospitalRoomId;
        this.patientId = patientId;
    }

    // Getters and setters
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

    public Long getHospitalRoomId() {
        return hospitalRoomId;
    }

    public void setHospitalRoomId(Long hospitalRoomId) {
        this.hospitalRoomId = hospitalRoomId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }
}