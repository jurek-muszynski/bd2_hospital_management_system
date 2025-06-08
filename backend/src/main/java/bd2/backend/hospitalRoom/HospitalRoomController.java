// src/main/java/bd2/backend/hospitalroom/HospitalRoomController.java
package bd2.backend.hospitalRoom;

import bd2.backend.hospitalRoom.HospitalRoomResponseDTO.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
    public List<HospitalRoomResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET /api/hospitalRooms/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> getById(@PathVariable Long id) {
        Optional<HospitalRoom> room = service.getById(id);
        return room.map(value -> ResponseEntity.ok(convertToResponseDTO(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/hospitalRooms/add
    @PostMapping("/add")
    public ResponseEntity<HospitalRoomResponseDTO> create(@RequestBody HospitalRoom room) {
        HospitalRoom created = service.create(room);
        return ResponseEntity.ok(convertToResponseDTO(created));
    }

    // PUT /api/hospitalRooms/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> update(@PathVariable Long id, @RequestBody HospitalRoom room) {
        HospitalRoom updated = service.update(id, room);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/hospitalRooms/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }

    private HospitalRoomResponseDTO convertToResponseDTO(HospitalRoom room) {
        return new HospitalRoomResponseDTO(
                room.getId(),
                room.getType(),
                room.getCapacity(),
                room.getFloor(),
                new DepartmentRef(room.getDepartment().getId())
        );
    }
}
