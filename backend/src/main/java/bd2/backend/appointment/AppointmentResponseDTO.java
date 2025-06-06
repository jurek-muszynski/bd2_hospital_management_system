package bd2.backend.appointment;

import java.time.LocalDate;

public class AppointmentResponseDTO {

    private Long id;
    private String reason;
    private Character status;
    private LocalDate appointmentDate;

    private DoctorShortInfo doctor;

    private PatientShortInfo patient;

    public AppointmentResponseDTO(Long id, String reason, Character status,
                                  LocalDate appointmentDate, DoctorShortInfo doctor,
                                  PatientShortInfo patient) {
        this.id = id;
        this.reason = reason;
        this.status = status;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
        this.patient = patient;
    }

    // Gettery

    public Long getId() {
        return id;
    }

    public String getReason() {
        return reason;
    }

    public Character getStatus() {
        return status;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public DoctorShortInfo getDoctor() {
        return doctor;
    }

    public PatientShortInfo getPatient() {
        return patient;
    }

    // Wewnętrzne klasy DTO do uproszczonych danych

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

        // gettery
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
}
