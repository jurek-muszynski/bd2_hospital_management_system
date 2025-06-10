package bd2.backend.medicalDocument;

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
public class MedicalDocumentService {

    private final MedicalDocumentRepository repository;
    private final MedicalHistoryRepository medicalHistoryRepository;
    private final DoctorRepository doctorRepository;

    @Autowired
    public MedicalDocumentService(MedicalDocumentRepository repository,
                                  MedicalHistoryRepository medicalHistoryRepository,
                                  DoctorRepository doctorRepository) {
        this.repository = repository;
        this.medicalHistoryRepository = medicalHistoryRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<MedicalDocumentResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<MedicalDocumentResponseDTO> getById(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO);
    }

    public MedicalDocumentResponseDTO create(MedicalDocument document) {
        // MedicalHistory jest opcjonalny
        if (document.getMedicalHistory() != null && document.getMedicalHistory().getId() != null) {
            MedicalHistory medicalHistory = medicalHistoryRepository.findById(document.getMedicalHistory().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalHistory not found"));
            document.setMedicalHistory(medicalHistory);
        } else {
            document.setMedicalHistory(null);
        }

        // Doctor jest opcjonalny
        if (document.getDoctor() != null && document.getDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(document.getDoctor().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
            document.setDoctor(doctor);
        } else {
            document.setDoctor(null);
        }

        MedicalDocument saved = repository.save(document);
        return convertToDTO(saved);
    }

    public MedicalDocumentResponseDTO update(Long id, MedicalDocument updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setType(updatedData.getType());
            existing.setContent(updatedData.getContent());
            existing.setUploadDate(updatedData.getUploadDate());
            existing.setExpiryDate(updatedData.getExpiryDate());

            // MedicalHistory - update lub null (jeśli jawnie podano)
            if (updatedData.getMedicalHistory() != null) {
                if (updatedData.getMedicalHistory().getId() != null) {
                    MedicalHistory medicalHistory = medicalHistoryRepository.findById(updatedData.getMedicalHistory().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalHistory not found"));
                    existing.setMedicalHistory(medicalHistory);
                } else {
                    existing.setMedicalHistory(null);
                }
            }
            // jeśli updatedData.getMedicalHistory() == null, to zostawiamy jak jest

            // Doctor - update lub null
            if (updatedData.getDoctor() != null) {
                if (updatedData.getDoctor().getId() != null) {
                    Doctor doctor = doctorRepository.findById(updatedData.getDoctor().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
                    existing.setDoctor(doctor);
                } else {
                    existing.setDoctor(null);
                }
            }
            // jeśli updatedData.getDoctor() == null, to zostawiamy jak jest

            MedicalDocument saved = repository.save(existing);
            return convertToDTO(saved);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalDocument not found with id " + id));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalDocument not found with id " + id);
        }
        repository.deleteById(id);
    }

    private MedicalDocumentResponseDTO convertToDTO(MedicalDocument document) {
        return new MedicalDocumentResponseDTO(
            document.getId(),
            document.getType(),
            document.getContent(),
            document.getUploadDate(),
            document.getExpiryDate(),
            document.getMedicalHistory() != null ?
                new MedicalDocumentResponseDTO.MedicalHistoryRef(document.getMedicalHistory().getId()) : null,
            document.getDoctor() != null ?
                new MedicalDocumentResponseDTO.DoctorRef(document.getDoctor().getId()) : null
        );
    }
}
