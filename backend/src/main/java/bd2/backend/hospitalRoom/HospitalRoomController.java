// src/main/java/bd2/backend/hospitalroom/HospitalRoomController.java
package bd2.backend.hospitalRoom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    @GetMapping("/all")
    public List<HospitalRoomResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> getById(@PathVariable Long id) {
        Optional<HospitalRoom> room = service.getById(id);
        return room.map(value -> ResponseEntity.ok(convertToResponseDTO(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<HospitalRoomResponseDTO> create(@RequestBody HospitalRoom room) {
        HospitalRoom created = service.create(room);
        return new ResponseEntity<>(convertToResponseDTO(created), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> update(@PathVariable Long id, @RequestBody HospitalRoom room) {
        HospitalRoom updated = service.update(id, room);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private HospitalRoomResponseDTO convertToResponseDTO(HospitalRoom room) {
        HospitalRoomResponseDTO.DepartmentShortInfo departmentInfo = new HospitalRoomResponseDTO.DepartmentShortInfo(
                room.getDepartment().getId(),
                room.getDepartment().getName()
        );

        return new HospitalRoomResponseDTO(
                room.getId(),
                room.getType(),
                room.getCapacity(),
                room.getFloor(),
                departmentInfo
        );
    }
}
