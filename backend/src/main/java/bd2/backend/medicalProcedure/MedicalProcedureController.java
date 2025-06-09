package bd2.backend.medicalProcedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/medicalProcedures")
public class MedicalProcedureController {

    private final MedicalProcedureService service;

    @Autowired
    public MedicalProcedureController(MedicalProcedureService service) {
        this.service = service;
    }

    // GET /api/medicalProcedures/all
    @GetMapping("/all")
    public List<MedicalProcedureResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET /api/medicalProcedures/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<MedicalProcedureResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(procedure -> ResponseEntity.ok(convertToResponseDTO(procedure)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/medicalProcedures/add
    @PostMapping("/add")
    public ResponseEntity<MedicalProcedureResponseDTO> create(@RequestBody MedicalProcedure procedure) {
        MedicalProcedure created = service.create(procedure);
        return ResponseEntity.status(201).body(convertToResponseDTO(created));
    }

    // PUT /api/medicalProcedures/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<MedicalProcedureResponseDTO> update(@PathVariable Long id, @RequestBody MedicalProcedure procedure) {
        MedicalProcedure updated = service.update(id, procedure);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/medicalProcedures/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private MedicalProcedureResponseDTO convertToResponseDTO(MedicalProcedure procedure) {
        return new MedicalProcedureResponseDTO(
                procedure.getId(),
                procedure.getName(),
                procedure.getDescription(),
                procedure.getCost(),
                procedure.getDuration()
        );
    }
}
