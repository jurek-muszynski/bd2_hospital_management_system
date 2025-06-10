package bd2.backend.billing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billings")
public class BillingController {

    private final BillingService service;

    @Autowired
    public BillingController(BillingService service) {
        this.service = service;
    }

    // GET /api/billings/all
    @GetMapping("/all")
    public List<BillingResponseDTO> getAll() {
        return service.getAll();
    }

    // GET /api/billings/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<BillingResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/billings/add
    @PostMapping("/add")
    public ResponseEntity<BillingResponseDTO> create(@RequestBody Billing billing) {
        BillingResponseDTO created = service.create(billing);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/billings/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<BillingResponseDTO> update(@PathVariable Long id, @RequestBody Billing updatedData) {
        BillingResponseDTO updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/billings/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
