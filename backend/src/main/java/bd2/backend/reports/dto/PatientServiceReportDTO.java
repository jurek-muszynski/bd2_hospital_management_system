package bd2.backend.reports.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientServiceReportDTO {
    private Integer patientId;
    private String firstName;
    private String lastName;
    private Integer appointment_count;
    private Integer diagnosis_count;
    private Integer lab_test_count;
    private Integer prescription_count;
    private Integer procedure_count;
}