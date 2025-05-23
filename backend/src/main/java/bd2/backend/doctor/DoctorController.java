package bd2.backend.doctor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService service;

    @Autowired
    public DoctorController(DoctorService service) {
        this.service = service;
    }

    // GET /api/doctors
    @GetMapping("/all")
    public List<Doctor> getAll() {
        return service.getAllDoctors();
    }

    // GET /api/doctors/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Doctor> getById(@PathVariable Long id) {
        return service.getDoctorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/doctors
    @PostMapping("/add")
    public ResponseEntity<Doctor> create(@RequestBody Doctor doctor) {
        Doctor created = service.createDoctor(doctor);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/doctors/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Doctor> update(@PathVariable Long id, @RequestBody Doctor doctor) {
        Doctor updated = service.updateDoctor(id, doctor);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/doctors/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
