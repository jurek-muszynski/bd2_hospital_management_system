package bd2.backend.medicalAuthority;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalAuthorityService {

    private final MedicalAuthorityRepository repository;

    @Autowired
    public MedicalAuthorityService(MedicalAuthorityRepository repository) {
        this.repository = repository;
    }

    public List<MedicalAuthority> getAll() {
        return repository.findAll();
    }

    public Optional<MedicalAuthority> getById(Long id) {
        return repository.findById(id);
    }

    public MedicalAuthority create(MedicalAuthority medicalAuthority) {
        return repository.save(medicalAuthority);
    }

    public MedicalAuthority update(Long id, MedicalAuthority updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setPatient(updatedData.getPatient());
            existing.setAuthority(updatedData.getAuthority());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("MedicalAuthority with id " + id + " not found"));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("MedicalAuthority with id " + id + " not found");
        }
        repository.deleteById(id);
    }
}
