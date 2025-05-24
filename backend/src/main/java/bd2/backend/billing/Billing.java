package bd2.backend.billing;


import bd2.backend.patient.Patient;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "billing")
public class Billing {

    @Id
    @SequenceGenerator(
            name = "medical_authority_sequence",
            sequenceName = "medical_authority_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "medical_authority_sequence"
    )
    private Long id;

    private Integer totalAmount;

    private Character paymentStatus;

    private LocalDate dateIssued;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    public Billing() {
    }

    public Billing(Integer totalAmount, Character paymentStatus, LocalDate dateIssued, Patient patient) {
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.dateIssued = dateIssued;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Integer totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Character getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(Character paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getDateIssued() {
        return dateIssued;
    }

    public void setDateIssued(LocalDate dateIssued) {
        this.dateIssued = dateIssued;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    public String toString() {
        return "Billing{" +
                "id=" + id +
                ", totalAmount=" + totalAmount +
                ", paymentStatus=" + paymentStatus +
                ", dateIssued=" + dateIssued +
                ", patient=" + patient +
                '}';
    }
}
