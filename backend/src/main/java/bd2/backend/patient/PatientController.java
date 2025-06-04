package bd2.backend.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    @Autowired
    public PatientController(PatientService service) {
        this.service = service;
    }

    // GET /api/patients
    @GetMapping("/all")
    public List<PatientResponseDTO> getAll() {
        List<Patient> patients = service.getAllPatients();
        return patients.stream()
                .map(patient -> new PatientResponseDTO(
                        patient.getId(),
                        patient.getFirstName(),
                        patient.getLastName(),
                        patient.getDateOfBirth(),
                        patient.getGender(),
                        patient.getEmail(),
                        patient.getMobile(),
                        patient.getAddress(),
                        patient.getRole(),
                        patient.getMedicalHistory() != null ? patient.getMedicalHistory().getId() : null
                ))
                .toList();
    }


    // GET /api/patients/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Patient> getById(@PathVariable Long id) {
        return service.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/patients
    @PostMapping("/add")
    public ResponseEntity<Patient> create(@RequestBody Patient patient) {
        Patient created = service.createPatient(patient);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/patients/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Patient> update(@PathVariable Long id, @RequestBody Patient patient) {
        Patient updated = service.updatePatient(id, patient);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/patients/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
