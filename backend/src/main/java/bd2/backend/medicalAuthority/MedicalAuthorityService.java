package bd2.backend.medicalAuthority;

import bd2.backend.authority.Authority;
import bd2.backend.authority.AuthorityRepository;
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
public class MedicalAuthorityService {

    private final MedicalAuthorityRepository repository;
    private final PatientRepository patientRepository;
    private final AuthorityRepository authorityRepository;

    @Autowired
    public MedicalAuthorityService(MedicalAuthorityRepository repository,
                                   PatientRepository patientRepository,
                                   AuthorityRepository authorityRepository) {
        this.repository = repository;
        this.patientRepository = patientRepository;
        this.authorityRepository = authorityRepository;
    }

    public List<MedicalAuthorityResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<MedicalAuthorityResponseDTO> getById(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO);
    }

    public MedicalAuthorityResponseDTO create(MedicalAuthority medicalAuthority) {
        // Walidacja i pobranie patient
        if (medicalAuthority.getPatient() == null || medicalAuthority.getPatient().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
        }
        Patient patient = patientRepository.findById(medicalAuthority.getPatient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
        medicalAuthority.setPatient(patient);

        // Walidacja i pobranie authority
        if (medicalAuthority.getAuthority() == null || medicalAuthority.getAuthority().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Authority ID is required");
        }
        Authority authority = authorityRepository.findById(medicalAuthority.getAuthority().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Authority not found"));
        medicalAuthority.setAuthority(authority);

        MedicalAuthority saved = repository.save(medicalAuthority);
        return convertToDTO(saved);
    }

    public MedicalAuthorityResponseDTO update(Long id, MedicalAuthority updatedData) {
        return repository.findById(id).map(existing -> {
            // Patient update
            if (updatedData.getPatient() != null) {
                if (updatedData.getPatient().getId() != null) {
                    Patient patient = patientRepository.findById(updatedData.getPatient().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
                    existing.setPatient(patient);
                } else {
                    // klient jawnie chce usunąć powiązanie
                    existing.setPatient(null);
                }
            }
            // jeśli updatedData.getPatient() == null, pozostaw istniejącą wartość

            // Authority update
            if (updatedData.getAuthority() != null) {
                if (updatedData.getAuthority().getId() != null) {
                    Authority authority = authorityRepository.findById(updatedData.getAuthority().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Authority not found"));
                    existing.setAuthority(authority);
                } else {
                    existing.setAuthority(null);
                }
            }
            // jeśli updatedData.getAuthority() == null, pozostaw istniejącą wartość

            MedicalAuthority saved = repository.save(existing);
            return convertToDTO(saved);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalAuthority with id " + id + " not found"));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalAuthority with id " + id + " not found");
        }
        repository.deleteById(id);
    }

    private MedicalAuthorityResponseDTO convertToDTO(MedicalAuthority medicalAuthority) {
        return new MedicalAuthorityResponseDTO(
            medicalAuthority.getId(),
            new MedicalAuthorityResponseDTO.PatientRef(medicalAuthority.getPatient().getId()),
            new MedicalAuthorityResponseDTO.AuthorityRef(medicalAuthority.getAuthority().getId())
        );
    }
}
