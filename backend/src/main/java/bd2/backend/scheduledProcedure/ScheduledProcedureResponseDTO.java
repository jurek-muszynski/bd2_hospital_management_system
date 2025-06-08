package bd2.backend.scheduledProcedure;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO used for returning scheduled procedure data.
 * Contains full information about the procedure and its related entities.
 */
public class ScheduledProcedureResponseDTO {
    private Long id;
    private LocalDate date;
    private char status;
    private Float procedureTime;
    private HospitalRoomRef hospitalRoom;
    private MedicalProcedureRef medicalProcedure;
    private DoctorRef doctor;
    private PatientRef patient;

    public ScheduledProcedureResponseDTO() {
    }

    public ScheduledProcedureResponseDTO(Long id, LocalDate date, char status, Float procedureTime,
            HospitalRoomRef hospitalRoom, MedicalProcedureRef medicalProcedure,
            DoctorRef doctor, PatientRef patient) {
        this.id = id;
        this.date = date;
        this.status = status;
        this.procedureTime = procedureTime;
        this.hospitalRoom = hospitalRoom;
        this.medicalProcedure = medicalProcedure;
        this.doctor = doctor;
        this.patient = patient;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public char getStatus() {
        return status;
    }

    public Float getProcedureTime() {
        return procedureTime;
    }

    public HospitalRoomRef getHospitalRoom() {
        return hospitalRoom;
    }

    public MedicalProcedureRef getMedicalProcedure() {
        return medicalProcedure;
    }

    public DoctorRef getDoctor() {
        return doctor;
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

    public static class MedicalProcedureRef {
        private Long id;

        public MedicalProcedureRef() {
        }

        public MedicalProcedureRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }

    public static class DoctorRef {
        private Long id;

        public DoctorRef() {
        }

        public DoctorRef(Long id) {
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