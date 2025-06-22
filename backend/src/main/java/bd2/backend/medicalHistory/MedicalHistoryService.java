package bd2.backend.medicalHistory;

import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public List<MedicalHistoryResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<MedicalHistoryResponseDTO> getById(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO);
    }

    // HotFix
    public Optional<MedicalHistory> getEntityById(Long id) {
        return repository.findById(id);
    }

    public MedicalHistoryResponseDTO create(MedicalHistory medicalHistory) {
        if (medicalHistory.getPatient() == null || medicalHistory.getPatient().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
        }
        Patient patient = patientRepository.findById(medicalHistory.getPatient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
        medicalHistory.setPatient(patient);

        MedicalHistory saved = repository.save(medicalHistory);
        return convertToDTO(saved);
    }

    public MedicalHistoryResponseDTO update(Long id, MedicalHistory updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setStartDate(updatedData.getStartDate());

            if (updatedData.getPatient() == null || updatedData.getPatient().getId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
            }
            Patient patient = patientRepository.findById(updatedData.getPatient().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
            existing.setPatient(patient);

            MedicalHistory saved = repository.save(existing);
            return convertToDTO(saved);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical history not found with id " + id));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical history not found with id " + id);
        }
        repository.deleteById(id);
    }

    private MedicalHistoryResponseDTO convertToDTO(MedicalHistory medicalHistory) {
        return new MedicalHistoryResponseDTO(
            medicalHistory.getId(),
            medicalHistory.getStartDate(),
            new MedicalHistoryResponseDTO.PatientRef(medicalHistory.getPatient().getId())
        );
    }

    public Optional<MedicalHistory> getByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }
}
