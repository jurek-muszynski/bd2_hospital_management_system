// src/main/java/bd2/backend/hospitalroom/HospitalRoomController.java
package bd2.backend.hospitalRoom;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hospitalRooms")
public class HospitalRoomController {

    private final HospitalRoomService hospitalRoomService;
    private final DepartmentService departmentService;

    @Autowired
    public HospitalRoomController(HospitalRoomService hospitalRoomService, DepartmentService departmentService) {
        this.hospitalRoomService = hospitalRoomService;
        this.departmentService = departmentService;
    }

    // GET /api/hospitalRooms/all
    @GetMapping("/all")
    public List<HospitalRoomResponseDTO> getAll() {
        return hospitalRoomService.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET /api/hospitalRooms/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> getById(@PathVariable Long id) {
        return hospitalRoomService.getById(id)
                .map(this::convertToResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalRooms/add
    @PostMapping("/add")
    public ResponseEntity<HospitalRoomResponseDTO> create(@RequestBody HospitalRoomRequestDTO dto) {
        Department department = departmentService.getDepartmentById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));

        HospitalRoom room = new HospitalRoom(
                dto.getType(),
                dto.getCapacity(),
                dto.getFloor(),
                dto.getIsOccupied(),
                department
        );

        HospitalRoom created = hospitalRoomService.create(room);
        return ResponseEntity.status(201).body(convertToResponseDTO(created));
    }

    // PUT /api/hospitalRooms/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> update(@PathVariable Long id,
                                                        @RequestBody HospitalRoomRequestDTO dto) {
        Department department = departmentService.getDepartmentById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));

        HospitalRoom room = new HospitalRoom(
                dto.getType(),
                dto.getCapacity(),
                dto.getFloor(),
                dto.getIsOccupied(),
                department
        );

        HospitalRoom updated = hospitalRoomService.update(id, room);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/hospitalRooms/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hospitalRoomService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private HospitalRoomResponseDTO convertToResponseDTO(HospitalRoom room) {
        return new HospitalRoomResponseDTO(
                room.getId(),
                room.getType(),
                room.getCapacity(),
                room.getFloor(),
                room.getIsOccupied(),
                new HospitalRoomResponseDTO.DepartmentShortInfo(
                        room.getDepartment().getId(),
                        room.getDepartment().getName()
                )
        );
    }
}
