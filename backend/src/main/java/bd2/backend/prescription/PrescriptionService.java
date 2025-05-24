package bd2.backend.prescription;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PrescriptionService {

    private final PrescriptionRepository repository;

    @Autowired
    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }

    public List<Prescription> getAll() {
        return repository.findAll();
    }

    public Optional<Prescription> getById(Long id) {
        return repository.findById(id);
    }

    public Prescription create(Prescription prescription) {
        return repository.save(prescription);
    }

    public Prescription update(Long id, Prescription updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setDrugName(updatedData.getDrugName());
            existing.setDosage(updatedData.getDosage());
            existing.setStartDate(updatedData.getStartDate());
            existing.setEndDate(updatedData.getEndDate());
            existing.setDoctor(updatedData.getDoctor());
            existing.setPatient(updatedData.getPatient());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Prescription not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
