package bd2.backend.doctor;

import java.time.LocalDate;

public class DoctorResponseDTO extends bd2.backend.common.PersonDTO {

    private String specialization;
    private DoctorDepartmentInfo departmentInfo;

    public DoctorResponseDTO(Long id, String firstName, String lastName, LocalDate dateOfBirth,
                             String gender, String email, String mobile, String address,
                             String specialization, DoctorDepartmentInfo departmentInfo) {
        super(id, firstName, lastName, dateOfBirth, gender, email, mobile, address);
        this.specialization = specialization;
        this.departmentInfo = departmentInfo;
    }


    public String getSpecialization() {
        return specialization;
    }

    public DoctorDepartmentInfo getDepartmentInfo() {
        return departmentInfo;
    }
}
