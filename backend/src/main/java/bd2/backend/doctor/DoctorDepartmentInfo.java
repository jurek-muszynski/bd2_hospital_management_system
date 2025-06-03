package bd2.backend.doctor;

import bd2.backend.department.DepartmentDoctorInfo;

public class DoctorDepartmentInfo {
    private Long id;
    private String name;

    private DepartmentDoctorInfo headDoctorInfo;

    public DoctorDepartmentInfo(Long id, String name, DepartmentDoctorInfo headDoctorInfo) {
        this.id = id;
        this.name = name;
        this.headDoctorInfo = headDoctorInfo;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public DepartmentDoctorInfo getHeadDoctorInfo() {
        return headDoctorInfo;
    }
}
