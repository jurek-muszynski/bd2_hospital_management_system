package bd2.backend.department;

import bd2.backend.location.Location;

public class DepartmentResponseDTO {
    private Long id;
    private String name;
    private String phoneNumber;

    private Location location;
    private Long headDoctorId;

    public DepartmentResponseDTO(Long id, String name, String phoneNumber, Location location, Long headDoctorId) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.location = location;
        this.headDoctorId = headDoctorId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Location getLocation() {
        return location;
    }

    public Long getHeadDoctorId() {
        return headDoctorId;
    }
}
