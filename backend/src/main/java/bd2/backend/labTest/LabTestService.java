package bd2.backend.labTest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LabTestService {

    private final LabTestRepository repository;

    @Autowired
    public LabTestService(LabTestRepository repository) {
        this.repository = repository;
    }

    public List<LabTest> getAll() {
        return repository.findAll();
    }

    public Optional<LabTest> getById(Long id) {
        return repository.findById(id);
    }

    public LabTest create(LabTest test) {
        return repository.save(test);
    }

    public LabTest update(Long id, LabTest updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setTestType(updatedData.getTestType());
            existing.setDateRequested(updatedData.getDateRequested());
            existing.setResultDate(updatedData.getResultDate());
            existing.setResult(updatedData.getResult());
            existing.setStatus(updatedData.getStatus());
            existing.setDoctor(updatedData.getDoctor());
            existing.setPatient(updatedData.getPatient());
            existing.setMedicalHistory(updatedData.getMedicalHistory());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("LabTest not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
