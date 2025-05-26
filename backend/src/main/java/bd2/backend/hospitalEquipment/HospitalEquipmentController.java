// src/main/java/bd2/backend/hospitalequipment/HospitalEquipmentController.java
package bd2.backend.hospitalEquipment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitalEquipments")
public class HospitalEquipmentController {

    private final HospitalEquipmentService service;

    @Autowired
    public HospitalEquipmentController(HospitalEquipmentService service) {
        this.service = service;
    }

    // GET /api/hospitalEquipments/all
    @GetMapping("/all")
    public List<HospitalEquipment> getAll() {
        return service.getAll();
    }

    // GET /api/hospitalEquipments/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalEquipment> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalEquipments/add
    @PostMapping("/add")
    public ResponseEntity<HospitalEquipment> create(@RequestBody HospitalEquipment eq) {
        HospitalEquipment created = service.create(eq);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/hospitalEquipments/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalEquipment> update(@PathVariable Long id,
                                                    @RequestBody HospitalEquipment eq) {
        HospitalEquipment updated = service.update(id, eq);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/hospitalEquipments/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
