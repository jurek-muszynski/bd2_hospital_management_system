package bd2.backend.patient;

import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.medicalHistory.MedicalHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository repo;
    private final MedicalHistoryService medicalHistoryService;

    @Autowired
    public PatientService(PatientRepository repo, MedicalHistoryService medicalHistoryService) {
        this.repo = repo;
        this.medicalHistoryService = medicalHistoryService;
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return repo.findById(id);
    }

    public Patient createPatient(Patient patient) {
        // pobierz medicalHistory z bazy na podstawie id (zakładam, że patient.getMedicalHistory() ma tylko id)
        Long medHistId = patient.getMedicalHistory() != null ? patient.getMedicalHistory().getId() : null;
        if (medHistId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "MedicalHistory ID must be provided");
        }
        MedicalHistory medicalHistory = medicalHistoryService.getById(medHistId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalHistory not found"));

        patient.setMedicalHistory(medicalHistory);

        return repo.save(patient);
    }

    public Patient updatePatient(Long id, Patient details) {
        Patient patient = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        if (details.getFirstName() != null) {
            patient.setFirstName(details.getFirstName());
        }
        if (details.getLastName() != null) {
            patient.setLastName(details.getLastName());
        }
        if (details.getDateOfBirth() != null) {
            patient.setDateOfBirth(details.getDateOfBirth());
        }
        if (details.getGender() != null) {
            patient.setGender(details.getGender());
        }
        if (details.getEmail() != null) {
            patient.setEmail(details.getEmail());
        }
        if (details.getMobile() != null) {
            patient.setMobile(details.getMobile());
        }
        if (details.getAddress() != null) {
            patient.setAddress(details.getAddress());
        }
        if (details.getRole() != null) {
            patient.setRole(details.getRole());
        }

        // MedicalHistory jest opcjonalny w update
        if (details.getMedicalHistory() != null) {
            Long medHistId = details.getMedicalHistory().getId();
            if (medHistId == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "MedicalHistory ID must be provided");
            }
            MedicalHistory medicalHistory = medicalHistoryService.getById(medHistId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalHistory not found"));
            patient.setMedicalHistory(medicalHistory);
        }

        return repo.save(patient);
    }


    public void deletePatient(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
        }
        repo.deleteById(id);
    }
}
