package bd2.backend.medicalProcedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<MedicalProcedure> getAll() {
        return service.getAll();
    }

    // GET /api/medicalProcedures/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<MedicalProcedure> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/medicalProcedures/add
    @PostMapping("/add")
    public ResponseEntity<MedicalProcedure> create(@RequestBody MedicalProcedure mp) {
        MedicalProcedure created = service.create(mp);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/medicalProcedures/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<MedicalProcedure> update(@PathVariable Long id, @RequestBody MedicalProcedure mp) {
        MedicalProcedure updated = service.update(id, mp);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/medicalProcedures/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
