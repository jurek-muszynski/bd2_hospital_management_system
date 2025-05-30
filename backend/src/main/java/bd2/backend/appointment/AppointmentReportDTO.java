package bd2.backend.appointment;

import java.time.LocalDate;

public class AppointmentReportDTO {
    private Long appointmentId;
    private LocalDate appointmentDate;
    private Float appointmentTime;
    private String reason;
    private Character status;
    private Long doctorId;

    public AppointmentReportDTO() {
    }

    public AppointmentReportDTO(Long appointmentId, LocalDate appointmentDate, Float appointmentTime, String reason, Character status, Long doctorId) {
        this.appointmentId = appointmentId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = reason;
        this.status = status;
        this.doctorId = doctorId;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public Float getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(Float appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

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

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    @Override
    public String toString() {
        return "AppointmentReportDTO{" +
                "appointmentId=" + appointmentId +
                ", appointmentDate=" + appointmentDate +
                ", appointmentTime=" + appointmentTime +
                ", reason='" + reason + '\'' +
                ", status=" + status +
                ", doctorId=" + doctorId +
                '}';
    }
}

