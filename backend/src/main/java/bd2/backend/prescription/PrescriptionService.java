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

    public List<Prescription> getAll() {
        return repository.findAll();
    }

    public Optional<Prescription> getById(Long id) {
        return repository.findById(id);
    }

    public Prescription create(Prescription prescription) {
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

        return repository.save(prescription);
    }

    public Prescription update(Long id, Prescription updatedData) {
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

            return repository.save(existing);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prescription not found with id " + id));
    }


    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Prescription not found");
        }
        repository.deleteById(id);
    }
}
