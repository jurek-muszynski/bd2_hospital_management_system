package bd2.backend.billing;

import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillingService {

    private final BillingRepository repository;
    private final PatientRepository patientRepository;

    @Autowired
    public BillingService(BillingRepository repository, PatientRepository patientRepository) {
        this.repository = repository;
        this.patientRepository = patientRepository;
    }

    public List<Billing> getAll() {
        return repository.findAll();
    }

    public Optional<Billing> getById(Long id) {
        return repository.findById(id);
    }

    public Billing create(Billing billing) {
        if (billing.getPatient() != null && billing.getPatient().getId() != null) {
            Patient patient = patientRepository.findById(billing.getPatient().getId())
                    .orElseThrow(() -> new RuntimeException("Patient not found with id " + billing.getPatient().getId()));
            billing.setPatient(patient);
        }
        return repository.save(billing);
    }

    public Billing update(Long id, Billing updatedBilling) {
        return repository.findById(id)
                .map(existingBilling -> {
                    if (updatedBilling.getTotalAmount() != null) {
                        existingBilling.setTotalAmount(updatedBilling.getTotalAmount());
                    }
                    if (updatedBilling.getPaymentStatus() != null) {
                        existingBilling.setPaymentStatus(updatedBilling.getPaymentStatus());
                    }
                    if (updatedBilling.getDateIssued() != null) {
                        existingBilling.setDateIssued(updatedBilling.getDateIssued());
                    }

                    if (updatedBilling.getPatient() != null && updatedBilling.getPatient().getId() != null) {
                        Patient patient = patientRepository.findById(updatedBilling.getPatient().getId())
                                .orElseThrow(() -> new RuntimeException("Patient not found with id " + updatedBilling.getPatient().getId()));
                        existingBilling.setPatient(patient);
                    }

                    return repository.save(existingBilling);
                })
                .orElseThrow(() -> new RuntimeException("Billing with id " + id + " not found"));
    }


    public void delete(Long id) {
        repository.deleteById(id);
    }
}
