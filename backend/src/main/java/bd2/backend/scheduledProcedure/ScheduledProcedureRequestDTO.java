package bd2.backend.scheduledProcedure;

import java.time.LocalDate;

/**
 * DTO used for creating or updating a scheduled procedure.
 * Contains only IDs of related entities (Doctor, Patient, HospitalRoom, MedicalProcedure).
 */
public class ScheduledProcedureRequestDTO {
    private LocalDate date;
    private Character status;
    private Float procedureTime;
    private Long hospitalRoomId;
    private Long medicalProcedureId;
    private Long doctorId;
    private Long patientId;

    public ScheduledProcedureRequestDTO() {
    }

    public ScheduledProcedureRequestDTO(LocalDate date,
                                      Character status,
                                      Float procedureTime,
                                      Long hospitalRoomId,
                                      Long medicalProcedureId,
                                      Long doctorId,
                                      Long patientId) {
        this.date = date;
        this.status = status;
        this.procedureTime = procedureTime;
        this.hospitalRoomId = hospitalRoomId;
        this.medicalProcedureId = medicalProcedureId;
        this.doctorId = doctorId;
        this.patientId = patientId;
    }

    // Getters and setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Character getStatus() {
        return status;
    }

    public void setStatus(Character status) {
        this.status = status;
    }

    public Float getProcedureTime() {
        return procedureTime;
    }

    public void setProcedureTime(Float procedureTime) {
        this.procedureTime = procedureTime;
    }

    public Long getHospitalRoomId() {
        return hospitalRoomId;
    }

    public void setHospitalRoomId(Long hospitalRoomId) {
        this.hospitalRoomId = hospitalRoomId;
    }

    public Long getMedicalProcedureId() {
        return medicalProcedureId;
    }

    public void setMedicalProcedureId(Long medicalProcedureId) {
        this.medicalProcedureId = medicalProcedureId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }
}