package bd2.backend.scheduledProcedure;

import bd2.backend.scheduledProcedure.ScheduledProcedureResponseDTO.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/scheduledProcedures")
public class ScheduledProcedureController {

    private final ScheduledProcedureService scheduledProcedureService;

    @Autowired
    public ScheduledProcedureController(ScheduledProcedureService scheduledProcedureService) {
        this.scheduledProcedureService = scheduledProcedureService;
    }

    // GET /api/scheduledProcedures/all
    @GetMapping("/all")
    public ResponseEntity<List<ScheduledProcedureResponseDTO>> getAll() {
        List<ScheduledProcedureResponseDTO> procedures = scheduledProcedureService.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(procedures);
    }

    // GET /api/scheduledProcedures/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<ScheduledProcedureResponseDTO> getById(@PathVariable Long id) {
        return scheduledProcedureService.getById(id)
                .map(procedure -> ResponseEntity.ok(convertToResponseDTO(procedure)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/scheduledProcedures/add
    @PostMapping("/add")
    public ResponseEntity<ScheduledProcedureResponseDTO> create(@RequestBody ScheduledProcedure procedure) {
        ScheduledProcedure created = scheduledProcedureService.create(procedure);
        return ResponseEntity.ok(convertToResponseDTO(created));
    }

    // PUT /api/scheduledProcedures/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<ScheduledProcedureResponseDTO> update(@PathVariable Long id, @RequestBody ScheduledProcedure procedure) {
        ScheduledProcedure updated = scheduledProcedureService.update(id, procedure);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/scheduledProcedures/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        scheduledProcedureService.delete(id);
        return ResponseEntity.ok().build();
    }

    private ScheduledProcedureResponseDTO convertToResponseDTO(ScheduledProcedure procedure) {
        return new ScheduledProcedureResponseDTO(
                procedure.getId(),
                procedure.getDate(),
                procedure.getStatus().charAt(0),
                procedure.getProcedureTime(),
                new HospitalRoomRef(procedure.getHospitalRoom().getId()),
                new MedicalProcedureRef(procedure.getMedicalProcedure().getId()),
                new DoctorRef(procedure.getDoctor().getId()),
                new PatientRef(procedure.getPatient().getId())
        );
    }
}
