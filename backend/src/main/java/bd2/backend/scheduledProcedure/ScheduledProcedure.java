package bd2.backend.scheduledProcedure;

import bd2.backend.doctor.Doctor;
import bd2.backend.patient.Patient;
import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.medicalProcedure.MedicalProcedure;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDate;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = ScheduledProcedure.class)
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

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "status", length = 1, nullable = false)
    private String status; // czy tu nie powinien być char tak jak w Modelu?

    @Column(name = "procedure_time", nullable = false)
    private Float procedureTime;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hospital_room_id", nullable = false)
    private HospitalRoom hospitalRoom;

    @ManyToOne(optional = false)
    @JoinColumn(name = "medical_procedure_id", nullable = false)
    private MedicalProcedure medicalProcedure;

    @ManyToOne(optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    public ScheduledProcedure() {}

    public ScheduledProcedure(LocalDate date,
                              String status,
                              HospitalRoom hospitalRoom,
                              MedicalProcedure medicalProcedure,
                              Doctor doctor,
                              Patient patient) {
        this.date = date;
        this.status = status;
        this.hospitalRoom = hospitalRoom;
        this.medicalProcedure = medicalProcedure;
        this.doctor = doctor;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        // czy tu nie powinien być char?
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public HospitalRoom getHospitalRoom() {
        return hospitalRoom;
    }
    public void setHospitalRoom(HospitalRoom hospitalRoom) {
        this.hospitalRoom = hospitalRoom;
    }

    public MedicalProcedure getMedicalProcedure() {
        return medicalProcedure;
    }
    public void setMedicalProcedure(MedicalProcedure medicalProcedure) {
        this.medicalProcedure = medicalProcedure;
    }

    public Doctor getDoctor() {
        return doctor;
    }
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Float getProcedureTime() {
        return procedureTime;
    }

    public void setProcedureTime(Float procedureTime) {
        this.procedureTime = procedureTime;
    }


    @Override
    public String toString() {
        return "ScheduledProcedure{" +
                "id=" + id +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", procedureTime=" + procedureTime +
                ", hospitalRoom=" + hospitalRoom +
                ", medicalProcedure=" + medicalProcedure +
                ", doctor=" + doctor +
                ", patient=" + patient +
                '}';
    }
}
