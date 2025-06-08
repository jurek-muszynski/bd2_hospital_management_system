// src/main/java/bd2/backend/hospitalbed/HospitalBedController.java
package bd2.backend.hospitalBed;

import bd2.backend.hospitalBed.HospitalBedResponseDTO.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hospitalBed")
public class HospitalBedController {

    private final HospitalBedService hospitalBedService;

    @Autowired
    public HospitalBedController(HospitalBedService hospitalBedService) {
        this.hospitalBedService = hospitalBedService;
    }

    // GET /api/hospitalBed/all
    @GetMapping("/all")
    public ResponseEntity<List<HospitalBedResponseDTO>> getAll() {
        List<HospitalBedResponseDTO> beds = hospitalBedService.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(beds);
    }

    // GET /api/hospitalBed/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalBedResponseDTO> getById(@PathVariable Long id) {
        return hospitalBedService.getById(id)
                .map(bed -> ResponseEntity.ok(convertToResponseDTO(bed)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/hospitalBed/add
    @PostMapping("/add")
    public ResponseEntity<HospitalBedResponseDTO> create(@RequestBody HospitalBed bed) {
        HospitalBed created = hospitalBedService.create(bed);
        return ResponseEntity.ok(convertToResponseDTO(created));
    }

    // PUT /api/hospitalBed/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalBedResponseDTO> update(@PathVariable Long id, @RequestBody HospitalBed bed) {
        HospitalBed updated = hospitalBedService.update(id, bed);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/hospitalBed/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hospitalBedService.delete(id);
        return ResponseEntity.ok().build();
    }

    private HospitalBedResponseDTO convertToResponseDTO(HospitalBed bed) {
        return new HospitalBedResponseDTO(
                bed.getId(),
                bed.getOccupiedFromDate(),
                bed.getOccupiedToDate(),
                new HospitalRoomRef(bed.getHospitalRoom().getId()),
                bed.getPatient() != null ? new PatientRef(bed.getPatient().getId()) : null
        );
    }
}
