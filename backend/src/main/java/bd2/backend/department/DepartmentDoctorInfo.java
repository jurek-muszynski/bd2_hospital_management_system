package bd2.backend.department;

public class DepartmentDoctorInfo {
    private Long doctorId;
    private String firstName;
    private String lastName;

    public DepartmentDoctorInfo(Long doctorId, String firstName, String lastName) {
        this.doctorId = doctorId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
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
}
