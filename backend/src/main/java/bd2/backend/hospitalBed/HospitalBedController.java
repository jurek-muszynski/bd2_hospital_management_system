// src/main/java/bd2/backend/hospitalbed/HospitalBedController.java
package bd2.backend.hospitalBed;

import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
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
    private final HospitalRoomService hospitalRoomService;
    private final PatientService patientService;

    @Autowired
    public HospitalBedController(HospitalBedService service, HospitalRoomService hospitalRoomService, PatientService patientService) {
        this.service = service;
        this.hospitalRoomService = hospitalRoomService;
        this.patientService = patientService;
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
    public ResponseEntity<HospitalBedResponseDTO> create(@RequestBody HospitalBedRequestDTO dto) {
        Optional<HospitalRoom> room = hospitalRoomService.getById(dto.getHospitalRoomId());
        if (room.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Optional<Patient> patient = patientService.getPatientById(dto.getPatientId());
        if (patient.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        HospitalBed bed = new HospitalBed();
        bed.setOccupiedFromDate(dto.getOccupiedFromDate());
        bed.setOccupiedToDate(dto.getOccupiedToDate());
        bed.setHospitalRoom(room.get());
        bed.setPatient(patient.get());

        HospitalBed created = service.create(bed);
        return new ResponseEntity<>(convertToResponseDTO(created), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<HospitalBedResponseDTO> update(@PathVariable Long id, @RequestBody HospitalBedRequestDTO dto) {
        Optional<HospitalBed> existingBed = service.getById(id);
        if (existingBed.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Optional<HospitalRoom> room = hospitalRoomService.getById(dto.getHospitalRoomId());
        if (room.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Optional<Patient> patient = patientService.getPatientById(dto.getPatientId());
        if (patient.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        HospitalBed bed = existingBed.get();
        bed.setOccupiedFromDate(dto.getOccupiedFromDate());
        bed.setOccupiedToDate(dto.getOccupiedToDate());
        bed.setHospitalRoom(room.get());
        bed.setPatient(patient.get());

        HospitalBed updated = service.update(id, bed);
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
