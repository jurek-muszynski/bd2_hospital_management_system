package bd2.backend.billing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillingService {

    private final BillingRepository repository;

    @Autowired
    public BillingService(BillingRepository repository) {
        this.repository = repository;
    }

    public List<Billing> getAll() {
        return repository.findAll();
    }

    public Optional<Billing> getById(Long id) {
        return repository.findById(id);
    }

    public Billing create(Billing billing) {
        return repository.save(billing);
    }

    public Billing update(Long id, Billing updatedBilling) {
        return repository.findById(id)
                .map(existingBilling -> {
                    existingBilling.setTotalAmount(updatedBilling.getTotalAmount());
                    existingBilling.setPaymentStatus(updatedBilling.getPaymentStatus());
                    existingBilling.setDateIssued(updatedBilling.getDateIssued());
                    existingBilling.setPatient(updatedBilling.getPatient());
                    return repository.save(existingBilling);
                })
                .orElseThrow(() -> new RuntimeException("Billing with id " + id + " not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
