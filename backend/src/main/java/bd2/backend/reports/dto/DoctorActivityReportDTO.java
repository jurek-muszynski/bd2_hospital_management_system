package bd2.backend.reports.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorActivityReportDTO {
    private Integer doctorId;
    private String firstName;
    private String lastName;
    private Integer appointmentCount;
    private Integer procedureCount;
    private Integer prescriptionCount;
}