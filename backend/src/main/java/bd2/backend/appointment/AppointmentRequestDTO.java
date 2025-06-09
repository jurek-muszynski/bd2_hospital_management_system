package bd2.backend.appointment;

import java.time.LocalDate;

/**
 * DTO używany do tworzenia lub aktualizacji wizyty (Appointment).
 * Zawiera tylko ID powiązanych encji (Doctor, Patient, MedicalHistory).
 */
public class AppointmentRequestDTO {

    private String reason;
    private Character status;
    private LocalDate appointmentDate;
    private Long doctorId;
    private Long patientId;
    private Long medicalHistoryId;

    public AppointmentRequestDTO() {
    }

    public AppointmentRequestDTO(String reason,
                                 Character status,
                                 LocalDate appointmentDate,
                                 Long doctorId,
                                 Long patientId,
                                 Long medicalHistoryId) {
        this.reason = reason;
        this.status = status;
        this.appointmentDate = appointmentDate;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.medicalHistoryId = medicalHistoryId;
    }

    // Gettery i settery

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Character getStatus() {
        return status;
    }

    public void setStatus(Character status) {
        this.status = status;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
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

    public Long getMedicalHistoryId() {
        return medicalHistoryId;
    }

    public void setMedicalHistoryId(Long medicalHistoryId) {
        this.medicalHistoryId = medicalHistoryId;
    }
}
