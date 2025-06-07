package bd2.backend.doctor;

import bd2.backend.shift.Shift;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    @Autowired
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // GET /api/doctors/all
    @GetMapping("/all")
    public List<DoctorResponseDTO> getAll() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return doctors.stream()
                .map(doctor -> new DoctorResponseDTO(
                        doctor.getId(),
                        doctor.getFirstName(),
                        doctor.getLastName(),
                        doctor.getDateOfBirth(),
                        doctor.getGender(),
                        doctor.getEmail(),
                        doctor.getMobile(),
                        doctor.getAddress(),
                        doctor.getSpecialization(),
                        new DoctorDepartmentInfo(
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName())
                        )
                )
                .toList();
    }

    // GET /api/doctors/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<DoctorResponseDTO> getById(@PathVariable Long id) {

        return doctorService.getDoctorById(id)
                .map(doctor -> new DoctorResponseDTO(
                        doctor.getId(),
                        doctor.getFirstName(),
                        doctor.getLastName(),
                        doctor.getDateOfBirth(),
                        doctor.getGender(),
                        doctor.getEmail(),
                        doctor.getMobile(),
                        doctor.getAddress(),
                        doctor.getSpecialization(),
                        new DoctorDepartmentInfo(
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName())
                        )
                )
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/doctors/add
    @PostMapping("/add")
    public ResponseEntity<DoctorResponseDTO> create(@RequestBody Doctor doctor) {


        Doctor created = doctorService.createDoctor(doctor);

        return ResponseEntity.status(201).body(
                new DoctorResponseDTO(
                        created.getId(),
                        created.getFirstName(),
                        created.getLastName(),
                        created.getDateOfBirth(),
                        created.getGender(),
                        created.getAddress(),
                        created.getEmail(),
                        created.getMobile(),
                        created.getSpecialization(),
                        new DoctorDepartmentInfo(
                                created.getDepartment().getId(),
                                created.getDepartment().getName())

                )
        );
    }

    // PUT /api/doctors/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<DoctorResponseDTO> update(@PathVariable Long id, @RequestBody Doctor doctor) {
        Doctor updated = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(
                new DoctorResponseDTO(
                        updated.getId(),
                        updated.getFirstName(),
                        updated.getLastName(),
                        updated.getDateOfBirth(),
                        updated.getGender(),
                        updated.getAddress(),
                        updated.getEmail(),
                        updated.getMobile(),
                        updated.getSpecialization(),
                        new DoctorDepartmentInfo(
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName())

                        )
                );
    }

    // DELETE /api/doctors/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available/today")
    public ResponseEntity<List<DoctorWithShiftDTO>> getAvailableDoctorsForToday() {
        return ResponseEntity.ok(doctorService.getAvailableDoctorsForToday());
    }

    @GetMapping("/available")
    public ResponseEntity<List<DoctorWithShiftDTO>> getAvailableDoctorsForDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(doctorService.getAvailableDoctorsForDate(date));
    }

    @PostMapping("/{doctorId}/availability")
    public ResponseEntity<Shift> setDoctorAvailability(
            @PathVariable Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam boolean isAvailable) {
        return ResponseEntity.ok(doctorService.setDoctorAvailability(doctorId, date, isAvailable));
    }
}
