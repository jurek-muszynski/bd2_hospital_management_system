// src/main/java/bd2/backend/hospitalequipment/HospitalEquipmentController.java
package bd2.backend.hospitalEquipment;

import bd2.backend.hospitalEquipment.HospitalEquipmentResponseDTO.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hospitalEquipment")
// wcześniej było "Equipments"
public class HospitalEquipmentController {

    private final HospitalEquipmentService hospitalEquipmentService;

    @Autowired
    public HospitalEquipmentController(HospitalEquipmentService hospitalEquipmentService) {
        this.hospitalEquipmentService = hospitalEquipmentService;
    }

    // GET /api/hospitalEquipment/all
    @GetMapping("/all")
    public ResponseEntity<List<HospitalEquipmentResponseDTO>> getAll() {
        List<HospitalEquipmentResponseDTO> equipment = hospitalEquipmentService.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(equipment);
    }

    // GET /api/hospitalEquipment/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalEquipmentResponseDTO> getById(@PathVariable Long id) {
        return hospitalEquipmentService.getById(id)
                .map(eq -> ResponseEntity.ok(convertToResponseDTO(eq)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalEquipment/add
    @PostMapping("/add")
    public ResponseEntity<HospitalEquipmentResponseDTO> create(@RequestBody HospitalEquipment equipment) {
        HospitalEquipment created = hospitalEquipmentService.create(equipment);
        return ResponseEntity.ok(convertToResponseDTO(created));
    }

    // PUT /api/hospitalEquipment/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalEquipmentResponseDTO> update(@PathVariable Long id, @RequestBody HospitalEquipment equipment) {
        HospitalEquipment updated = hospitalEquipmentService.update(id, equipment);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/hospitalEquipment/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hospitalEquipmentService.delete(id);
        return ResponseEntity.ok().build();
    }

    private HospitalEquipmentResponseDTO convertToResponseDTO(HospitalEquipment equipment) {
        return new HospitalEquipmentResponseDTO(
                equipment.getId(),
                equipment.getName(),
                equipment.getType(),
                equipment.getIsUsed(),
                equipment.getDescription(),
                equipment.getLastMaintenanceDate(),
                new HospitalEquipmentResponseDTO.HospitalRoomRef(equipment.getHospitalRoom().getId())
        );
    }
}
