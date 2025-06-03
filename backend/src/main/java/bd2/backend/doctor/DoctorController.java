package bd2.backend.doctor;

import bd2.backend.shift.Shift;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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

    @GetMapping("/available/today")
    public ResponseEntity<List<DoctorWithShiftDTO>> getAvailableDoctorsForToday() {
        return ResponseEntity.ok(service.getAvailableDoctorsForToday());
    }

    @GetMapping("/available")
    public ResponseEntity<List<DoctorWithShiftDTO>> getAvailableDoctorsForDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(service.getAvailableDoctorsForDate(date));
    }

    @PostMapping("/{doctorId}/availability")
    public ResponseEntity<Shift> setDoctorAvailability(
            @PathVariable Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam boolean isAvailable) {
        return ResponseEntity.ok(service.setDoctorAvailability(doctorId, date, isAvailable));
    }
}
