package bd2.backend.diagnosis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diagnoses")
public class DiagnosisController {

    private final DiagnosisService service;

    @Autowired
    public DiagnosisController(DiagnosisService service) {
        this.service = service;
    }

    // GET /api/diagnoses/all
    @GetMapping("/all")
    public List<Diagnosis> getAll() {
        return service.getAll();
    }

    // GET /api/diagnoses/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Diagnosis> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/diagnoses/add
    @PostMapping("/add")
    public ResponseEntity<Diagnosis> create(@RequestBody Diagnosis diagnosis) {
        Diagnosis created = service.create(diagnosis);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/diagnoses/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Diagnosis> update(@PathVariable Long id, @RequestBody Diagnosis updatedData) {
        Diagnosis updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/diagnoses/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
