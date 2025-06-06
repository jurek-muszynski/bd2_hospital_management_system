package bd2.backend.medicalProcedure;

import bd2.backend.medicalHistory.MedicalHistory;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.math.BigDecimal;


@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        scope = MedicalProcedure.class)
@Entity
@Table(name = "medical_procedure")
public class MedicalProcedure {

    @Id
    @SequenceGenerator(
            name = "medicalProcedure_sequence",
            sequenceName = "medicalProcedure_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "medicalProcedure_sequence"
    )
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", length = 4000)
    private String description;

    @Column(name = "cost", precision = 10, scale = 2)
    private BigDecimal cost;

    @Column(name = "duration")
    private Double duration;

    public MedicalProcedure() {}

    public MedicalProcedure(String name, String description, BigDecimal cost, Double duration) {
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.duration = duration;
    }

    public Long getId() {
        return id;
    }
    // no setter for id

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getCost() {
        return cost;
    }
    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public Double getDuration() {
        return duration;
    }
    public void setDuration(Double duration) {
        this.duration = duration;
    }
}
