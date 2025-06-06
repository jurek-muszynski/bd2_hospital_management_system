// src/main/java/bd2/backend/hospitalroom/HospitalRoomController.java
package bd2.backend.hospitalRoom;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentService;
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
    private final DepartmentService departmentService;

    @Autowired
    public HospitalRoomController(HospitalRoomService service, DepartmentService departmentService) {
        this.service = service;
        this.departmentService = departmentService;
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
    public ResponseEntity<HospitalRoomResponseDTO> create(@RequestBody HospitalRoomRequestDTO dto) {
        Optional<Department> department = departmentService.getDepartmentById(dto.getDepartmentId());
        if (department.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        HospitalRoom room = new HospitalRoom();
        room.setType(dto.getType());
        room.setCapacity(dto.getCapacity());
        room.setFloor(dto.getFloor());
        room.setDepartment(department.get());

        HospitalRoom created = service.create(room);
        return new ResponseEntity<>(convertToResponseDTO(created), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalRoomResponseDTO> update(@PathVariable Long id, @RequestBody HospitalRoomRequestDTO dto) {
        Optional<HospitalRoom> existingRoom = service.getById(id);
        if (existingRoom.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Optional<Department> department = departmentService.getDepartmentById(dto.getDepartmentId());
        if (department.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        HospitalRoom room = existingRoom.get();
        room.setType(dto.getType());
        room.setCapacity(dto.getCapacity());
        room.setFloor(dto.getFloor());
        room.setDepartment(department.get());

        HospitalRoom updated = service.update(id, room);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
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
