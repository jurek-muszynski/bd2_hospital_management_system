package bd2.backend.prescription;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    @Autowired
    public PrescriptionController(PrescriptionService service) {
        this.service = service;
    }

    // GET /api/prescriptions/all
    @GetMapping("/all")
    public List<PrescriptionResponseDTO> getAll() {
        return service.getAll();
    }

    // GET /api/prescriptions/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<PrescriptionResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/prescriptions/add
    @PostMapping("/add")
    public ResponseEntity<PrescriptionResponseDTO> create(@RequestBody Prescription prescription) {
        PrescriptionResponseDTO created = service.create(prescription);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/prescriptions/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<PrescriptionResponseDTO> update(@PathVariable Long id, @RequestBody Prescription updatedData) {
        PrescriptionResponseDTO updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/prescriptions/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
