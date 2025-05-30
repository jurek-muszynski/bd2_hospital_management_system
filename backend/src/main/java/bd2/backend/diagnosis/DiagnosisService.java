package bd2.backend.diagnosis;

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
public class DiagnosisService {

    private final DiagnosisRepository diagnosisRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final MedicalHistoryRepository medicalHistoryRepository;

    @Autowired
    public DiagnosisService(
            DiagnosisRepository diagnosisRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository,
            MedicalHistoryRepository medicalHistoryRepository
    ) {
        this.diagnosisRepository = diagnosisRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.medicalHistoryRepository = medicalHistoryRepository;
    }

    public List<Diagnosis> getAll() {
        return diagnosisRepository.findAll();
    }

    public Optional<Diagnosis> getById(Long id) {
        return diagnosisRepository.findById(id);
    }

    public Diagnosis create(Diagnosis diagnosis) {
        Doctor doctor = null;
        if (diagnosis.getDoctor() != null && diagnosis.getDoctor().getId() != null) {
            doctor = doctorRepository.findById(diagnosis.getDoctor().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
        }

        Patient patient = patientRepository.findById(diagnosis.getPatient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        MedicalHistory history = null;
        if (diagnosis.getMedicalHistory() != null && diagnosis.getMedicalHistory().getId() != null) {
            history = medicalHistoryRepository.findById(diagnosis.getMedicalHistory().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalHistory not found"));
        }

        diagnosis.setDoctor(doctor);
        diagnosis.setPatient(patient);
        diagnosis.setMedicalHistory(history);

        return diagnosisRepository.save(diagnosis);
    }

    public Diagnosis update(Long id, Diagnosis updatedData) {
        return diagnosisRepository.findById(id).map(existing -> {
            if (updatedData.getDescription() != null) {
                existing.setDescription(updatedData.getDescription());
            }

            if (updatedData.getDoctor() != null) {
                if (updatedData.getDoctor().getId() != null) {
                    Doctor doctor = doctorRepository.findById(updatedData.getDoctor().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
                    existing.setDoctor(doctor);
                } else {
                    existing.setDoctor(null);
                }
            }

            if (updatedData.getPatient() != null && updatedData.getPatient().getId() != null) {
                Patient patient = patientRepository.findById(updatedData.getPatient().getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
                existing.setPatient(patient);
            }

            if (updatedData.getMedicalHistory() != null) {
                if (updatedData.getMedicalHistory().getId() != null) {
                    MedicalHistory history = medicalHistoryRepository.findById(updatedData.getMedicalHistory().getId())
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalHistory not found"));
                    existing.setMedicalHistory(history);
                } else {
                    existing.setMedicalHistory(null);
                }
            }

            return diagnosisRepository.save(existing);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Diagnosis not found with id " + id));
    }


    public void delete(Long id) {
        diagnosisRepository.deleteById(id);
    }
}
