package bd2.backend.appointment;


import bd2.backend.appointment.Appointment;
import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.medicalHistory.MedicalHistoryRepository;
import bd2.backend.medicalHistory.MedicalHistoryService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;
    private final PatientService patientService;
    private final MedicalHistoryService medicalHistoryService;


    @Autowired
    public AppointmentController(AppointmentService service, DoctorService doctorService, PatientService patientService, MedicalHistoryService medicalHistoryService) {
        this.appointmentService = service;
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.medicalHistoryService = medicalHistoryService;
    }

    @GetMapping("/all")
    public List<AppointmentResponseDTO> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAll();
        return appointments.stream()
                .map(appointment -> new AppointmentResponseDTO(
                        appointment.getId(),
                        appointment.getReason(),
                        appointment.getStatus(),
                        appointment.getAppointmentDate(),
                        new AppointmentResponseDTO.DoctorShortInfo(
                                appointment.getDoctor().getId(),
                                appointment.getDoctor().getFirstName(),
                                appointment.getDoctor().getLastName()
                        ),
                        new AppointmentResponseDTO.PatientShortInfo(
                                appointment.getMedicalHistory().getPatient().getId(),
                                appointment.getMedicalHistory().getPatient().getFirstName(),
                                appointment.getMedicalHistory().getPatient().getLastName(),
                                appointment.getMedicalHistory().getPatient().getDateOfBirth(),
                                appointment.getMedicalHistory().getPatient().getGender(),
                                appointment.getMedicalHistory().getPatient().getEmail(),
                                appointment.getMedicalHistory().getPatient().getMobile()
                        )
                ))
                .toList();
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        return appointmentService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<AppointmentResponseDTO> create(@RequestBody AppointmentRequestDTO dto) {
        // Pobierz powiązane encje
        Doctor doctor = doctorService.getDoctorById(dto.getDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found"));

        MedicalHistory medicalHistory = null;
        if (dto.getMedicalHistoryId() != null) {
            medicalHistory = medicalHistoryService.getEntityById(dto.getMedicalHistoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Medical history not found"));
        } else {
            throw new IllegalArgumentException("Medical history is required.");
        }

        // Stwórz encję Appointment bez pola patient
        Appointment toCreate = new Appointment(
                dto.getReason(),
                dto.getStatus(),
                dto.getAppointmentDate(),
                null, // appointmentTime - opcjonalne
                doctor,
                medicalHistory
        );

        Appointment created = appointmentService.create(toCreate);

        // Wyciągnij pacjenta przez medicalHistory
        Patient patient = created.getMedicalHistory().getPatient();

        // Zbuduj DTO odpowiedzi
        AppointmentResponseDTO response = new AppointmentResponseDTO(
                created.getId(),
                created.getReason(),
                created.getStatus(),
                created.getAppointmentDate(),
                new AppointmentResponseDTO.DoctorShortInfo(
                        created.getDoctor().getId(),
                        created.getDoctor().getFirstName(),
                        created.getDoctor().getLastName()
                ),
                new AppointmentResponseDTO.PatientShortInfo(
                        patient.getId(),
                        patient.getFirstName(),
                        patient.getLastName(),
                        patient.getDateOfBirth(),
                        patient.getGender(),
                        patient.getEmail(),
                        patient.getMobile()
                )
        );

        return ResponseEntity.status(201).body(response);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<Appointment> update(@PathVariable Long id, @RequestBody Appointment updatedData) {
        Appointment updated = appointmentService.update(id, updatedData);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        appointmentService.delete(id);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping("/report")
//    public ResponseEntity<List<AppointmentReportDTO>> getAppointmentsByPatientAndMonth(
//            @RequestParam Long patientId,
//            @RequestParam int year,
//            @RequestParam int month) {
//        return ResponseEntity.ok(service.getAppointmentsByPatientAndMonth(patientId, year, month));
//    }

}
