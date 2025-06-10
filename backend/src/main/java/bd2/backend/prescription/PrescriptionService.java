package bd2.backend.prescription;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PrescriptionService {

    private final PrescriptionRepository repository;
    private final DoctorService doctorService;
    private final PatientService patientService;

    @Autowired
    public PrescriptionService(PrescriptionRepository repository,
                               DoctorService doctorService,
                               PatientService patientService) {
        this.repository = repository;
        this.doctorService = doctorService;
        this.patientService = patientService;
    }

    public List<PrescriptionResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<PrescriptionResponseDTO> getById(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO);
    }

    public PrescriptionResponseDTO create(Prescription prescription) {
        // pobieramy doctor po id
        Long doctorId = prescription.getDoctor() != null ? prescription.getDoctor().getId() : null;
        if (doctorId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor ID must be provided");
        }
        Doctor doctor = doctorService.getDoctorById(doctorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));

        // pobieramy patient po id
        Long patientId = prescription.getPatient() != null ? prescription.getPatient().getId() : null;
        if (patientId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID must be provided");
        }
        Patient patient = patientService.getPatientById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        // ustawiamy pobrane encje
        prescription.setDoctor(doctor);
        prescription.setPatient(patient);

        Prescription saved = repository.save(prescription);
        return convertToDTO(saved);
    }

    public PrescriptionResponseDTO update(Long id, Prescription updatedData) {
        return repository.findById(id).map(existing -> {
            if (updatedData.getDrugName() != null) {
                existing.setDrugName(updatedData.getDrugName());
            }
            if (updatedData.getDosage() != null) {
                existing.setDosage(updatedData.getDosage());
            }
            if (updatedData.getStartDate() != null) {
                existing.setStartDate(updatedData.getStartDate());
            }
            if (updatedData.getEndDate() != null) {
                existing.setEndDate(updatedData.getEndDate());
            }

            // Aktualizacja doctor tylko jeśli podano i ma ID
            if (updatedData.getDoctor() != null) {
                Long doctorId = updatedData.getDoctor().getId();
                if (doctorId == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor ID must be provided");
                }
                Doctor doctor = doctorService.getDoctorById(doctorId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
                existing.setDoctor(doctor);
            }

            // Aktualizacja patient tylko jeśli podano i ma ID
            if (updatedData.getPatient() != null) {
                Long patientId = updatedData.getPatient().getId();
                if (patientId == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID must be provided");
                }
                Patient patient = patientService.getPatientById(patientId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
                existing.setPatient(patient);
            }

            Prescription saved = repository.save(existing);
            return convertToDTO(saved);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prescription not found with id " + id));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Prescription not found");
        }
        repository.deleteById(id);
    }

    private PrescriptionResponseDTO convertToDTO(Prescription prescription) {
        return new PrescriptionResponseDTO(
            prescription.getId(),
            prescription.getDrugName(),
            prescription.getDosage(),
            prescription.getStartDate(),
            prescription.getEndDate(),
            new PrescriptionResponseDTO.DoctorRef(prescription.getDoctor().getId()),
            new PrescriptionResponseDTO.PatientRef(prescription.getPatient().getId())
        );
    }
}
