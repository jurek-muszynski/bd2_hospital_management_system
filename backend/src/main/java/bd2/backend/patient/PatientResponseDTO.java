package bd2.backend.patient;

import bd2.backend.dto.PersonDTO;
import java.time.LocalDate;

public class PatientResponseDTO extends PersonDTO {

    private Long medicalHistoryId;

    public PatientResponseDTO(Long id,
                              String firstName,
                              String lastName,
                              LocalDate dateOfBirth,
                              String gender,
                              String email,
                              String mobile,
                              String address,
                              String role,
                              Long medicalHistoryId) {
        super(id, firstName, lastName, dateOfBirth, gender, email, mobile, address, role);
        this.medicalHistoryId = medicalHistoryId;
    }

    public Long getMedicalHistoryId() {
        return medicalHistoryId;
    }

    public void setMedicalHistoryId(Long medicalHistoryId) {
        this.medicalHistoryId = medicalHistoryId;
    }
}
