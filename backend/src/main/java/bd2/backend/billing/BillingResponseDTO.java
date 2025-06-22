package bd2.backend.billing;

import java.time.LocalDate;

/**
 * DTO used for returning billing data.
 * Contains essential information about the billing and its related patient.
 */
public class BillingResponseDTO {
    private Long id;
    private Integer totalAmount;
    private Character paymentStatus;
    private LocalDate dateIssued;
    private PatientRef patient;

    public BillingResponseDTO() {
    }

    public BillingResponseDTO(Long id, Integer totalAmount, Character paymentStatus, LocalDate dateIssued, PatientRef patient) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.dateIssued = dateIssued;
        this.patient = patient;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public Integer getTotalAmount() {
        return totalAmount;
    }

    public Character getPaymentStatus() {
        return paymentStatus;
    }

    public LocalDate getDateIssued() {
        return dateIssued;
    }

    public PatientRef getPatient() {
        return patient;
    }

    public static class PatientRef {
        private Long id;

        public PatientRef() {
        }

        public PatientRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}