package bd2.backend.diagnosis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DiagnosisService {

    private final DiagnosisRepository repository;

    @Autowired
    public DiagnosisService(DiagnosisRepository repository) {
        this.repository = repository;
    }

    public List<Diagnosis> getAll() {
        return repository.findAll();
    }

    public Optional<Diagnosis> getById(Long id) {
        return repository.findById(id);
    }

    public Diagnosis create(Diagnosis diagnosis) {
        return repository.save(diagnosis);
    }

    public Diagnosis update(Long id, Diagnosis updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setDescription(updatedData.getDescription());
            existing.setDoctor(updatedData.getDoctor());
            existing.setPatient(updatedData.getPatient());
            existing.setMedicalHistory(updatedData.getMedicalHistory());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Diagnosis not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
