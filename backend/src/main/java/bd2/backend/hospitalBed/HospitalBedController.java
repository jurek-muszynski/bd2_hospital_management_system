// src/main/java/bd2/backend/hospitalbed/HospitalBedController.java
package bd2.backend.hospitalBed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hospitalBeds")
public class HospitalBedController {

    private final HospitalBedService service;

    @Autowired
    public HospitalBedController(HospitalBedService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<HospitalBedResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<HospitalBedResponseDTO> getById(@PathVariable Long id) {
        Optional<HospitalBed> bed = service.getById(id);
        return bed.map(value -> ResponseEntity.ok(convertToResponseDTO(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<HospitalBedResponseDTO> create(@RequestBody HospitalBed bed) {
        HospitalBed created = service.create(bed);
        return new ResponseEntity<>(convertToResponseDTO(created), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalBedResponseDTO> update(@PathVariable Long id, @RequestBody HospitalBed bed) {
        HospitalBed updated = service.update(id, bed);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private HospitalBedResponseDTO convertToResponseDTO(HospitalBed bed) {
        HospitalBedResponseDTO.HospitalRoomShortInfo roomInfo = new HospitalBedResponseDTO.HospitalRoomShortInfo(
                bed.getHospitalRoom().getId(),
                bed.getHospitalRoom().getType(),
                bed.getHospitalRoom().getFloor()
        );

        HospitalBedResponseDTO.PatientShortInfo patientInfo = new HospitalBedResponseDTO.PatientShortInfo(
                bed.getPatient().getId(),
                bed.getPatient().getFirstName(),
                bed.getPatient().getLastName()
        );

        return new HospitalBedResponseDTO(
                bed.getId(),
                bed.getOccupiedFromDate(),
                bed.getOccupiedToDate(),
                roomInfo,
                patientInfo
        );
    }
}
