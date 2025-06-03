package bd2.backend.doctor;

public class DoctorResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String specialization;

    private DoctorDepartmentInfo departmentInfo;

    public DoctorResponseDTO(Long id, String firstName, String lastName, String specialization, DoctorDepartmentInfo departmentInfo) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.departmentInfo = departmentInfo;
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

    public String getSpecialization() {
        return specialization;
    }

    public DoctorDepartmentInfo getDepartmentInfo() {
        return departmentInfo;
    }
}
