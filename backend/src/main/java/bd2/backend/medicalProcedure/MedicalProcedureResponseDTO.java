package bd2.backend.medicalProcedure;

import java.math.BigDecimal;

/**
 * DTO used for returning medical procedure data.
 * Contains full information about the procedure.
 */
public class MedicalProcedureResponseDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal cost;
    private Double duration;

    public MedicalProcedureResponseDTO() {
    }

    public MedicalProcedureResponseDTO(Long id, String name, String description, BigDecimal cost, Double duration) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.duration = duration;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public Double getDuration() {
        return duration;
    }
}