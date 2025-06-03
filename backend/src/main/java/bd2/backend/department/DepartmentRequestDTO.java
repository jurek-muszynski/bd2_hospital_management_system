package bd2.backend.department;

public class DepartmentRequestDTO {
    private Long id;
    private String name;
    private String phoneNumber;
    private Long locationId; // Assuming Location has an ID
    private Long headDoctorId; // Assuming Doctor has an ID

    public DepartmentRequestDTO() {}

    public DepartmentRequestDTO(Long id, String name, String phoneNumber, Long locationId, Long headDoctorId) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.locationId = locationId;
        this.headDoctorId = headDoctorId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Long getHeadDoctorId() {
        return headDoctorId;
    }

    public void setHeadDoctorId(Long headDoctorId) {
        this.headDoctorId = headDoctorId;
    }
}
