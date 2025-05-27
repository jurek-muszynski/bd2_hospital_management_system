package bd2.backend.appointment;



import bd2.backend.DTO.AppointmentReportDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/appointment")
public class AppointmentController {

    private final AppointmentService service;

    @Autowired
    public AppointmentController(AppointmentService service){
        this.service = service;
    }

    @GetMapping("/all")
    public List<Appointment> getAll() {
        return service.getAll();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<Appointment> create(@RequestBody Appointment appointment) {
        Appointment created = service.create(appointment);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Appointment> update(@PathVariable Long id, @RequestBody Appointment updatedData) {
        Appointment updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/report")
    public List<AppointmentReportDTO> getAppointmentsByPatientAndMonth(
            @RequestParam Long patientId,
            @RequestParam int year,
            @RequestParam int month) {
        return service.getAppointmentsByPatientAndMonth(patientId, year, month);
    }

}
