package bd2.backend.medicalDocument;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalDocumentService {

    private final MedicalDocumentRepository repository;

    @Autowired
    public MedicalDocumentService(MedicalDocumentRepository repository) {
        this.repository = repository;
    }

    public List<MedicalDocument> getAll() {
        return repository.findAll();
    }

    public Optional<MedicalDocument> getById(Long id) {
        return repository.findById(id);
    }

    public MedicalDocument create(MedicalDocument document) {
        return repository.save(document);
    }

    public MedicalDocument update(Long id, MedicalDocument updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setType(updatedData.getType());
            existing.setContent(updatedData.getContent());
            existing.setUploadDate(updatedData.getUploadDate());
            existing.setExpiryDate(updatedData.getExpiryDate());
            existing.setPatient(updatedData.getPatient());
            existing.setMedicalHistory(updatedData.getMedicalHistory());
            existing.setDoctor(updatedData.getDoctor());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("MedicalDocument not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
