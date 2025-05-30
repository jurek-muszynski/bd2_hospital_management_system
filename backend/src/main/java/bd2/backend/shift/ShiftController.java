package bd2.backend.shift;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shifts")
public class ShiftController {

    private final ShiftService service;

    @Autowired
    public ShiftController(ShiftService service) {
        this.service = service;
    }

    // GET /api/shifts/all
    @GetMapping("/all")
    public List<Shift> getAll() {
        return service.getAll();
    }

    // GET /api/shifts/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Shift> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/shifts/add
    @PostMapping("/add")
    public ResponseEntity<Shift> create(@RequestBody Shift shift) {
        Shift created = service.create(shift);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/shifts/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Shift> update(@PathVariable Long id, @RequestBody Shift updatedData) {
        Shift updated = service.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/shifts/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/report")
    public ResponseEntity<List<ShiftReportDTO>> getShiftReportByDate(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        List<ShiftReportDTO> reports = service.getShiftReportsByDate(date);
        return ResponseEntity.ok(reports);
    }

    @GetMapping("/available-shifts/{doctorId}")
    public ResponseEntity<List<AvailableShiftDTO>> getAvailableShifts(@PathVariable Long doctorId) {
        List<AvailableShiftDTO> shifts = service.getAvailableShiftsForDoctor(doctorId);
        return ResponseEntity.ok(shifts);
    }
}
