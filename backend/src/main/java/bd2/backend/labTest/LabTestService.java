package bd2.backend.labTest;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorRepository;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.medicalHistory.MedicalHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LabTestService {

    private final LabTestRepository repository;
    private final DoctorRepository doctorRepository;
    private final MedicalHistoryRepository medicalHistoryRepository;

    @Autowired
    public LabTestService(
            LabTestRepository repository,
            DoctorRepository doctorRepository,
            MedicalHistoryRepository medicalHistoryRepository) {
        this.repository = repository;
        this.doctorRepository = doctorRepository;
        this.medicalHistoryRepository = medicalHistoryRepository;
    }

    public List<LabTestResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<LabTestResponseDTO> getById(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO);
    }

    public LabTestResponseDTO create(LabTest test) {
        // Load required relations
        if (test.getDoctor() != null && test.getDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(test.getDoctor().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
            test.setDoctor(doctor);
        }

        if (test.getMedicalHistory() != null && test.getMedicalHistory().getId() != null) {
            MedicalHistory history = medicalHistoryRepository.findById(test.getMedicalHistory().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical history not found"));
            test.setMedicalHistory(history);
        }

        LabTest saved = repository.save(test);
        return convertToDTO(saved);
    }

    public LabTestResponseDTO update(Long id, LabTest updatedData) {
        return repository.findById(id).map(existing -> {
            if (updatedData.getTestType() != null) existing.setTestType(updatedData.getTestType());
            if (updatedData.getDateRequested() != null) existing.setDateRequested(updatedData.getDateRequested());
            if (updatedData.getResultDate() != null) existing.setResultDate(updatedData.getResultDate());
            if (updatedData.getResult() != null) existing.setResult(updatedData.getResult());
            if (updatedData.getStatus() != null) existing.setStatus(updatedData.getStatus());

            // Doctor update:
            if (updatedData.getDoctor() != null) {
                if (updatedData.getDoctor().getId() != null) {
                    Doctor doctor = doctorRepository.findById(updatedData.getDoctor().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
                    existing.setDoctor(doctor);
                } else {
                    // klient jawnie podał doctor=null
                    existing.setDoctor(null);
                }
            }
            // jeśli updatedData.getDoctor() == null, to zostawiamy istniejącą wartość

            // MedicalHistory update:
            if (updatedData.getMedicalHistory() != null) {
                if (updatedData.getMedicalHistory().getId() != null) {
                    MedicalHistory history = medicalHistoryRepository.findById(updatedData.getMedicalHistory().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medical history not found"));
                    existing.setMedicalHistory(history);
                } else {
                    existing.setMedicalHistory(null);
                }
            }
            // jeśli updatedData.getMedicalHistory() == null, zostawiamy bez zmian

            LabTest saved = repository.save(existing);
            return convertToDTO(saved);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "LabTest not found with id " + id));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "LabTest not found");
        }
        repository.deleteById(id);
    }

    private LabTestResponseDTO convertToDTO(LabTest labTest) {
        return new LabTestResponseDTO(
            labTest.getId(),
            labTest.getTestType(),
            labTest.getDateRequested(),
            labTest.getResultDate(),
            labTest.getResult(),
            labTest.getStatus(),
            new LabTestResponseDTO.DoctorRef(labTest.getDoctor().getId()),
            new LabTestResponseDTO.MedicalHistoryRef(labTest.getMedicalHistory().getId())
        );
    }
}
