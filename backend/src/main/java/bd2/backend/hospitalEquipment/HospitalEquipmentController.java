// src/main/java/bd2/backend/hospitalequipment/HospitalEquipmentController.java
package bd2.backend.hospitalEquipment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hospitalEquipment")
// wcześniej było "Equipments"
public class HospitalEquipmentController {

    private final HospitalEquipmentService service;

    @Autowired
    public HospitalEquipmentController(HospitalEquipmentService service) {
        this.service = service;
    }

    // GET /api/hospitalEquipments/all
    @GetMapping("/all")
    public List<HospitalEquipmentResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET /api/hospitalEquipments/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalEquipmentResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(equipment -> ResponseEntity.ok(convertToResponseDTO(equipment)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalEquipments/add
    @PostMapping("/add")
    public ResponseEntity<HospitalEquipmentResponseDTO> create(@RequestBody HospitalEquipment equipment) {
        HospitalEquipment created = service.create(equipment);
        return ResponseEntity.status(201).body(convertToResponseDTO(created));
    }

    // PUT /api/hospitalEquipments/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalEquipmentResponseDTO> update(@PathVariable Long id, @RequestBody HospitalEquipment equipment) {
        HospitalEquipment updated = service.update(id, equipment);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/hospitalEquipments/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private HospitalEquipmentResponseDTO convertToResponseDTO(HospitalEquipment equipment) {
        return new HospitalEquipmentResponseDTO(
                equipment.getId(),
                equipment.getName(),
                equipment.getType(),
                equipment.getIsUsed(),
                equipment.getDescription(),
                equipment.getLastMaintenanceDate(),
                new HospitalEquipmentResponseDTO.HospitalRoomShortInfo(
                        equipment.getHospitalRoom().getId(),
                        equipment.getHospitalRoom().getType(),
                        equipment.getHospitalRoom().getFloor()
                )
        );
    }
}
