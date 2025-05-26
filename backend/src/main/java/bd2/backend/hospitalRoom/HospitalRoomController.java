// src/main/java/bd2/backend/hospitalroom/HospitalRoomController.java
package bd2.backend.hospitalRoom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitalRooms")
public class HospitalRoomController {

    private final HospitalRoomService service;

    @Autowired
    public HospitalRoomController(HospitalRoomService service) {
        this.service = service;
    }

    // GET /api/hospitalRooms/all
    @GetMapping("/all")
    public List<HospitalRoom> getAll() {
        return service.getAll();
    }

    // GET /api/hospitalRooms/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalRoom> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalRooms/add
    @PostMapping("/add")
    public ResponseEntity<HospitalRoom> create(@RequestBody HospitalRoom room) {
        HospitalRoom created = service.create(room);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/hospitalRooms/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalRoom> update(@PathVariable Long id,
                                               @RequestBody HospitalRoom room) {
        HospitalRoom updated = service.update(id, room);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/hospitalRooms/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
