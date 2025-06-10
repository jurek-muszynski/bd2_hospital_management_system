package bd2.backend.labTest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/lab-test")
public class LabTestController {

    private final LabTestService service;

    @Autowired
    public LabTestController(LabTestService service){
        this.service = service;
    }

    @GetMapping("/all")
    public List<LabTestResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<LabTestResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<LabTestResponseDTO> create(@RequestBody LabTest test) {
        LabTestResponseDTO created = service.create(test);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<LabTestResponseDTO> update(@PathVariable Long id, @RequestBody LabTest updatedData) {
        LabTestResponseDTO updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
