package bd2.backend.medicalDocument;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-documents")
public class MedicalDocumentController {

    private final MedicalDocumentService service;

    @Autowired
    public MedicalDocumentController(MedicalDocumentService service) {
        this.service = service;
    }

    // GET /api/medical-documents/all
    @GetMapping("/all")
    public List<MedicalDocument> getAll() {
        return service.getAll();
    }

    // GET /api/medical-documents/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<MedicalDocument> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/medical-documents/add
    @PostMapping("/add")
    public ResponseEntity<MedicalDocument> create(@RequestBody MedicalDocument document) {
        MedicalDocument created = service.create(document);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/medical-documents/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<MedicalDocument> update(@PathVariable Long id, @RequestBody MedicalDocument updatedData) {
        MedicalDocument updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/medical-documents/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
