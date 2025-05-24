package bd2.backend.scheduledProcedure;

import bd2.backend.medicalProcedure.MedicalProcedure;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "scheduled_medical_procedures")
public class ScheduledProcedure {

    @Id
    @SequenceGenerator(
            name = "scheduledProcedure_sequence",
            sequenceName = "scheduledProcedure_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "scheduledProcedure_sequence"
    )
    private Long id;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status", length = 1)
    private String status;

    @Column(name = "hospital_room_id", nullable = false)
    private Long hospitalRoomId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medical_procedure_id", nullable = false)
    private MedicalProcedure medicalProcedure;

    @Column(name = "doctor_id", nullable = false)
    private Long doctorId;

    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    public ScheduledProcedure() {}

    public ScheduledProcedure(LocalDate date, String status, Long hospitalRoomId,
                              MedicalProcedure medicalProcedure, Long doctorId, Long patientId) {
        this.date = date;
        this.status = status;
        this.hospitalRoomId = hospitalRoomId;
        this.medicalProcedure = medicalProcedure;
        this.doctorId = doctorId;
        this.patientId = patientId;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public Long getHospitalRoomId() {
        return hospitalRoomId;
    }
    public void setHospitalRoomId(Long hospitalRoomId) {
        this.hospitalRoomId = hospitalRoomId;
    }

    public MedicalProcedure getMedicalProcedure() {
        return medicalProcedure;
    }
    public void setMedicalProcedure(MedicalProcedure medicalProcedure) {
        this.medicalProcedure = medicalProcedure;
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
