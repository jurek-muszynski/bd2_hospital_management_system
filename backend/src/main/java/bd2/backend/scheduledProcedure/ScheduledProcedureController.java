package bd2.backend.scheduledProcedure;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomService;
import bd2.backend.medicalProcedure.MedicalProcedure;
import bd2.backend.medicalProcedure.MedicalProcedureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/scheduledProcedures")
public class ScheduledProcedureController {

    private final ScheduledProcedureService service;
    private final DoctorService doctorService;
    private final PatientService patientService;
    private final HospitalRoomService hospitalRoomService;
    private final MedicalProcedureService medicalProcedureService;

    @Autowired
    public ScheduledProcedureController(ScheduledProcedureService service,
                                      DoctorService doctorService,
                                      PatientService patientService,
                                      HospitalRoomService hospitalRoomService,
                                      MedicalProcedureService medicalProcedureService) {
        this.service = service;
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.hospitalRoomService = hospitalRoomService;
        this.medicalProcedureService = medicalProcedureService;
    }

    // GET /api/scheduledProcedures/all
    @GetMapping("/all")
    public List<ScheduledProcedureResponseDTO> getAll() {
        return service.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET /api/scheduledProcedures/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<ScheduledProcedureResponseDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(sp -> ResponseEntity.ok(convertToResponseDTO(sp)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/scheduledProcedures/add
    @PostMapping("/add")
    public ResponseEntity<ScheduledProcedureResponseDTO> create(@RequestBody ScheduledProcedureRequestDTO dto) {
        ScheduledProcedure sp = convertToEntity(dto);
        ScheduledProcedure created = service.create(sp);
        return ResponseEntity.status(201).body(convertToResponseDTO(created));
    }

    // PUT /api/scheduledProcedures/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<ScheduledProcedureResponseDTO> update(@PathVariable Long id, @RequestBody ScheduledProcedureRequestDTO dto) {
        ScheduledProcedure sp = convertToEntity(dto);
        ScheduledProcedure updated = service.update(id, sp);
        return ResponseEntity.ok(convertToResponseDTO(updated));
    }

    // DELETE /api/scheduledProcedures/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ScheduledProcedureResponseDTO convertToResponseDTO(ScheduledProcedure sp) {
        return new ScheduledProcedureResponseDTO(
                sp.getId(),
                sp.getDate(),
                sp.getStatus().charAt(0), // getStatus zwraca String, czy na pewno ma tak być?
                sp.getProcedureTime(),
                new ScheduledProcedureResponseDTO.HospitalRoomShortInfo(
                        sp.getHospitalRoom().getId(),
                        sp.getHospitalRoom().getType(),
                        sp.getHospitalRoom().getDepartment().getName()
                ),
                new ScheduledProcedureResponseDTO.MedicalProcedureShortInfo(
                        sp.getMedicalProcedure().getId(),
                        sp.getMedicalProcedure().getName(),
                        sp.getMedicalProcedure().getDescription(),
                        sp.getMedicalProcedure().getCost().doubleValue()
                ),
                new ScheduledProcedureResponseDTO.DoctorShortInfo(
                        sp.getDoctor().getId(),
                        sp.getDoctor().getFirstName(),
                        sp.getDoctor().getLastName()
                ),
                new ScheduledProcedureResponseDTO.PatientShortInfo(
                        sp.getPatient().getId(),
                        sp.getPatient().getFirstName(),
                        sp.getPatient().getLastName(),
                        sp.getPatient().getDateOfBirth(),
                        sp.getPatient().getGender(),
                        sp.getPatient().getEmail(),
                        sp.getPatient().getMobile()
                )
        );
    }

    private ScheduledProcedure convertToEntity(ScheduledProcedureRequestDTO dto) {
        Doctor doctor = doctorService.getDoctorById(dto.getDoctorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
        Patient patient = patientService.getPatientById(dto.getPatientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
        HospitalRoom room = hospitalRoomService.getById(dto.getHospitalRoomId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));
        MedicalProcedure procedure = medicalProcedureService.getById(dto.getMedicalProcedureId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalProcedure not found"));

        ScheduledProcedure sp = new ScheduledProcedure(
                dto.getDate(),
                String.valueOf(dto.getStatus()),
                room,
                procedure,
                doctor,
                patient
        );
        sp.setProcedureTime(dto.getProcedureTime());
        return sp;
    }
}
