package bd2.backend.medicalAuthority;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicalAuthorities")
public class MedicalAuthorityController {

    private final MedicalAuthorityService service;

    @Autowired
    public MedicalAuthorityController(MedicalAuthorityService service) {
        this.service = service;
    }

    // GET /api/medical-authorities/all
    @GetMapping("/all")
    public List<MedicalAuthorityResponseDTO> getAll() {
        return service.getAll();
    }

    // GET /api/medical-authorities/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<MedicalAuthorityResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/medical-authorities/add
    @PostMapping("/add")
    public ResponseEntity<MedicalAuthorityResponseDTO> create(@RequestBody MedicalAuthority medicalAuthority) {
        MedicalAuthorityResponseDTO created = service.create(medicalAuthority);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/medical-authorities/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<MedicalAuthorityResponseDTO> update(@PathVariable Long id, @RequestBody MedicalAuthority updatedData) {
        MedicalAuthorityResponseDTO updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/medical-authorities/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

