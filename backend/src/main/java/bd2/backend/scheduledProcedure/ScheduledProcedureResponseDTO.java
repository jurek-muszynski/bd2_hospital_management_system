package bd2.backend.scheduledProcedure;

import java.time.LocalDate;

/**
 * DTO used for returning scheduled procedure data.
 * Contains full information about the procedure and related entities.
 */
public class ScheduledProcedureResponseDTO {
    private Long id;
    private LocalDate date;
    private Character status;
    private Float procedureTime;
    private HospitalRoomShortInfo hospitalRoom;
    private MedicalProcedureShortInfo medicalProcedure;
    private DoctorShortInfo doctor;
    private PatientShortInfo patient;

    public ScheduledProcedureResponseDTO(Long id,
                                       LocalDate date,
                                       Character status,
                                       Float procedureTime,
                                       HospitalRoomShortInfo hospitalRoom,
                                       MedicalProcedureShortInfo medicalProcedure,
                                       DoctorShortInfo doctor,
                                       PatientShortInfo patient) {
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

    public Character getStatus() {
        return status;
    }

    public Float getProcedureTime() {
        return procedureTime;
    }

    public HospitalRoomShortInfo getHospitalRoom() {
        return hospitalRoom;
    }

    public MedicalProcedureShortInfo getMedicalProcedure() {
        return medicalProcedure;
    }

    public DoctorShortInfo getDoctor() {
        return doctor;
    }

    public PatientShortInfo getPatient() {
        return patient;
    }

    // Nested static classes for short info
    public static class DoctorShortInfo {
        private Long id;
        private String firstName;
        private String lastName;

        public DoctorShortInfo(Long id, String firstName, String lastName) {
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

    public static class PatientShortInfo {
        private Long id;
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String gender;
        private String email;
        private String mobile;

        public PatientShortInfo(Long id, String firstName, String lastName,
                              LocalDate dateOfBirth, String gender,
                              String email, String mobile) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.dateOfBirth = dateOfBirth;
            this.gender = gender;
            this.email = email;
            this.mobile = mobile;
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

        public LocalDate getDateOfBirth() {
            return dateOfBirth;
        }

        public String getGender() {
            return gender;
        }

        public String getEmail() {
            return email;
        }

        public String getMobile() {
            return mobile;
        }
    }

    public static class HospitalRoomShortInfo {
        private Long id;
        private String roomNumber;
        private String department;

        public HospitalRoomShortInfo(Long id, String roomNumber, String department) {
            this.id = id;
            this.roomNumber = roomNumber;
            this.department = department;
        }

        public Long getId() {
            return id;
        }

        public String getRoomNumber() {
            return roomNumber;
        }

        public String getDepartment() {
            return department;
        }
    }

    public static class MedicalProcedureShortInfo {
        private Long id;
        private String name;
        private String description;
        private Double cost;

        public MedicalProcedureShortInfo(Long id, String name, String description, Double cost) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.cost = cost;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public Double getCost() {
            return cost;
        }
    }
}