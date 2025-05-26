// src/main/java/bd2/backend/hospitalbed/HospitalBedController.java
package bd2.backend.hospitalBed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitalBeds")
public class HospitalBedController {

    private final HospitalBedService service;

    @Autowired
    public HospitalBedController(HospitalBedService service) {
        this.service = service;
    }

    // GET /api/hospitalBeds/all
    @GetMapping("/all")
    public List<HospitalBed> getAll() {
        return service.getAll();
    }

    // GET /api/hospitalBeds/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalBed> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalBeds/add
    @PostMapping("/add")
    public ResponseEntity<HospitalBed> create(@RequestBody HospitalBed bed) {
        HospitalBed created = service.create(bed);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/hospitalBeds/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalBed> update(@PathVariable Long id,
                                              @RequestBody HospitalBed bed) {
        HospitalBed updated = service.update(id, bed);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/hospitalBeds/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
