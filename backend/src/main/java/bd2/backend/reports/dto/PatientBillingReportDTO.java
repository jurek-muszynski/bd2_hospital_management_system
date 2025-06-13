package bd2.backend.reports.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientBillingReportDTO {
    private Integer patientId;
    private String firstName;
    private String lastName;
    private BigDecimal billing;
}
