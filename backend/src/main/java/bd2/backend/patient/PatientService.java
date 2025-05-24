package bd2.backend.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository repo;

    @Autowired
    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return repo.findById(id);
    }

    public Patient createPatient(Patient patient) {
        return repo.save(patient);
    }

    public Patient updatePatient(Long id, Patient details) {
        Patient patient = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        patient.setFirstName(details.getFirstName());
        patient.setLastName(details.getLastName());
        patient.setDateOfBirth(details.getDateOfBirth());
        patient.setGender(details.getGender());
        patient.setEmail(details.getEmail());
        patient.setMobile(details.getMobile());
        patient.setAddress(details.getAddress());
        patient.setRole(details.getRole());
        patient.setMedicalHistoryId(details.getMedicalHistoryId());

        return repo.save(patient);
    }

    public void deletePatient(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
        }
        repo.deleteById(id);
    }
}
