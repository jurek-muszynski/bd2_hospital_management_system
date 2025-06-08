package bd2.backend.scheduledProcedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/scheduledProcedures")
public class ScheduledProcedureController {

    private final ScheduledProcedureService service;

    @Autowired
    public ScheduledProcedureController(ScheduledProcedureService service) {
        this.service = service;
    }

    // GET /api/scheduledProcedures/all
    @GetMapping("/all")
    public List<ScheduledProcedureResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET /api/scheduledProcedures/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<ScheduledProcedureResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(sp -> ResponseEntity.ok(convertToResponseDTO(sp)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/scheduledProcedures/add
    @PostMapping("/add")
    public ResponseEntity<ScheduledProcedureResponseDTO> create(@RequestBody ScheduledProcedure sp) {
        ScheduledProcedure created = service.create(sp);
        return ResponseEntity.status(201).body(convertToResponseDTO(created));
    }

    // PUT /api/scheduledProcedures/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<ScheduledProcedureResponseDTO> update(@PathVariable Long id, @RequestBody ScheduledProcedure sp) {
        ScheduledProcedure updated = service.update(id, sp);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/scheduledProcedures/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ScheduledProcedureResponseDTO convertToResponseDTO(ScheduledProcedure sp) {
        return new ScheduledProcedureResponseDTO(
                sp.getId(),
                sp.getDate(),
                sp.getStatus().charAt(0), // getStatus zwraca String, czy na pewno ma tak być?
                sp.getProcedureTime(),
                new ScheduledProcedureResponseDTO.HospitalRoomShortInfo(
                        sp.getHospitalRoom().getId(),
                        sp.getHospitalRoom().getType(),
                        sp.getHospitalRoom().getDepartment().getName()
                ),
                new ScheduledProcedureResponseDTO.MedicalProcedureShortInfo(
                        sp.getMedicalProcedure().getId(),
                        sp.getMedicalProcedure().getName(),
                        sp.getMedicalProcedure().getDescription(),
                        sp.getMedicalProcedure().getCost().doubleValue()
                ),
                new ScheduledProcedureResponseDTO.DoctorShortInfo(
                        sp.getDoctor().getId(),
                        sp.getDoctor().getFirstName(),
                        sp.getDoctor().getLastName()
                ),
                new ScheduledProcedureResponseDTO.PatientShortInfo(
                        sp.getPatient().getId(),
                        sp.getPatient().getFirstName(),
                        sp.getPatient().getLastName(),
                        sp.getPatient().getDateOfBirth(),
                        sp.getPatient().getGender(),
                        sp.getPatient().getEmail(),
                        sp.getPatient().getMobile()
                )
        );
    }
}
