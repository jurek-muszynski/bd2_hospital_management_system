package bd2.backend.doctor;

import java.time.LocalDate;

/**
 * DTO używany w zapytaniach POST/PUT do tworzenia lub aktualizacji lekarza.
 * Zawiera tylko te pola, które klient powinien podać:
 * - pola bazowej klasy Person (firstName, lastName, dateOfBirth, gender, email, mobile, address, role)
 * - pola specyficzne dla Doctor (specialization, departmentId)
 */
public class DoctorRequestDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String email;
    private String mobile;
    private String address;
    private String role;

    private String specialization;
    private Long departmentId;

    public DoctorRequestDTO() {}

    public DoctorRequestDTO(Long id,
                            String firstName,
                            String lastName,
                            LocalDate dateOfBirth,
                            String gender,
                            String email,
                            String mobile,
                            String address,
                            String role,
                            String specialization,
                            Long departmentId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
        this.role = role;
        this.specialization = specialization;
        this.departmentId = departmentId;
    }

    // ---------------------------------------
    // Gettery i settery
    // ---------------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}
