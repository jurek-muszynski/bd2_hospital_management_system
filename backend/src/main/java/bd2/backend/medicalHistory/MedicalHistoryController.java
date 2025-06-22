package bd2.backend.medicalHistory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-history")
public class MedicalHistoryController {

    private final MedicalHistoryService service;

    @Autowired
    public MedicalHistoryController(MedicalHistoryService service) {
        this.service = service;
    }

    // GET /api/medical-history/all
    @GetMapping("/all")
    public List<MedicalHistoryResponseDTO> getAll() {
        return service.getAll();
    }

    // GET /api/medical-history/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<MedicalHistoryResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/medical-history/add
    @PostMapping("/add")
    public ResponseEntity<MedicalHistoryResponseDTO> create(@RequestBody MedicalHistory medicalHistory) {
        MedicalHistoryResponseDTO created = service.create(medicalHistory);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/medical-history/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<MedicalHistoryResponseDTO> update(@PathVariable Long id, @RequestBody MedicalHistory updatedData) {
        MedicalHistoryResponseDTO updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/medical-history/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
