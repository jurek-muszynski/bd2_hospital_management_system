package bd2.backend.medicalDocument;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorRepository;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.medicalHistory.MedicalHistoryRepository;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalDocumentService {

    private final MedicalDocumentRepository repository;
    private final PatientRepository patientRepository;
    private final MedicalHistoryRepository medicalHistoryRepository;
    private final DoctorRepository doctorRepository;

    @Autowired
    public MedicalDocumentService(MedicalDocumentRepository repository,
                                  PatientRepository patientRepository,
                                  MedicalHistoryRepository medicalHistoryRepository,
                                  DoctorRepository doctorRepository) {
        this.repository = repository;
        this.patientRepository = patientRepository;
        this.medicalHistoryRepository = medicalHistoryRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<MedicalDocument> getAll() {
        return repository.findAll();
    }

    public Optional<MedicalDocument> getById(Long id) {
        return repository.findById(id);
    }

    public MedicalDocument create(MedicalDocument document) {
        // Pacjent jest wymagany
        if (document.getPatient() == null || document.getPatient().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
        }
        Patient patient = patientRepository.findById(document.getPatient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
        document.setPatient(patient);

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

        return repository.save(document);
    }

    public MedicalDocument update(Long id, MedicalDocument updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setType(updatedData.getType());
            existing.setContent(updatedData.getContent());
            existing.setUploadDate(updatedData.getUploadDate());
            existing.setExpiryDate(updatedData.getExpiryDate());

            // Pacjent jest wymagany
            if (updatedData.getPatient() == null || updatedData.getPatient().getId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID is required");
            }
            Patient patient = patientRepository.findById(updatedData.getPatient().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
            existing.setPatient(patient);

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

            return repository.save(existing);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalDocument not found with id " + id));
    }


    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalDocument not found with id " + id);
        }
        repository.deleteById(id);
    }
}
