package bd2.backend.medicalHistory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalHistoryService {

    private final MedicalHistoryRepository repository;

    @Autowired
    public MedicalHistoryService(MedicalHistoryRepository repository) {
        this.repository = repository;
    }

    public List<MedicalHistory> getAll() {
        return repository.findAll();
    }

    public Optional<MedicalHistory> getById(Long id) {
        return repository.findById(id);
    }

    public MedicalHistory create(MedicalHistory medicalHistory) {
        return repository.save(medicalHistory);
    }

    public MedicalHistory update(Long id, MedicalHistory updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setStartDate(updatedData.getStartDate());
            existing.setEndDate(updatedData.getEndDate());
            existing.setDoctor(updatedData.getDoctor());
            existing.setPatient(updatedData.getPatient());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Medical history not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
