package bd2.backend.medicalHistory;

import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalHistoryService {

    private final MedicalHistoryRepository repository;
    private final PatientRepository patientRepository;

    @Autowired
    public MedicalHistoryService(MedicalHistoryRepository repository,
                                 PatientRepository patientRepository) {
        this.repository = repository;
        this.patientRepository = patientRepository;
    }

    public List<MedicalHistory> getAll() {
        return repository.findAll();
    }

    public Optional<MedicalHistory> getById(Long id) {
        return repository.findById(id);
    }

    public MedicalHistory create(MedicalHistory medicalHistory) {
        if (medicalHistory.getPatient() == null || medicalHistory.getPatient().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
        }
        Patient patient = patientRepository.findById(medicalHistory.getPatient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
        medicalHistory.setPatient(patient);

        return repository.save(medicalHistory);
    }

    public MedicalHistory update(Long id, MedicalHistory updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setStartDate(updatedData.getStartDate());
            existing.setEndDate(updatedData.getEndDate());

            if (updatedData.getPatient() == null || updatedData.getPatient().getId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
            }
            Patient patient = patientRepository.findById(updatedData.getPatient().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
            existing.setPatient(patient);


            return repository.save(existing);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical history not found with id " + id));
    }


    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical history not found with id " + id);
        }
        repository.deleteById(id);
    }
}
