package bd2.backend.labTest;


import bd2.backend.medicalDocument.MedicalDocument;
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
    public List<LabTest> getAll() {
        return service.getAll();
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<LabTest> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping("/add")
    public ResponseEntity<LabTest> create(@RequestBody LabTest test) {
        LabTest created = service.create(test);
        return ResponseEntity.status(201).body(created);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<LabTest> update(@PathVariable Long id, @RequestBody LabTest updatedData) {
        LabTest updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
