package bd2.backend.scheduledProcedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scheduledProcedures")
public class ScheduledProcedureController {

    private final ScheduledProcedureService service;

    @Autowired
    public ScheduledProcedureController(ScheduledProcedureService service) {
        this.service = service;
    }

    // GET /api/scheduledProcedures/all
    @GetMapping("/all")
    public List<ScheduledProcedure> getAll() {
        return service.getAll();
    }

    // GET /api/scheduledProcedures/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<ScheduledProcedure> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/scheduledProcedures/add
    @PostMapping("/add")
    public ResponseEntity<ScheduledProcedure> create(@RequestBody ScheduledProcedure sp) {
        ScheduledProcedure created = service.create(sp);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/scheduledProcedures/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<ScheduledProcedure> update(@PathVariable Long id, @RequestBody ScheduledProcedure sp) {
        ScheduledProcedure updated = service.update(id, sp);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/scheduledProcedures/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
