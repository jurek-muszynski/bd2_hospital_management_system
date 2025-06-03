package bd2.backend.doctor;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentDoctorInfo;
import bd2.backend.department.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;
    private final DepartmentService departmentService;

    @Autowired
    public DoctorController(DoctorService doctorService, DepartmentService departmentService) {
        this.doctorService = doctorService;
        this.departmentService = departmentService;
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
                        doctor.getRole(),
                        doctor.getSpecialization(),
                        new DoctorDepartmentInfo(
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName(),
                                doctor.getDepartment().getHeadDoctor() != null ?
                                        new DepartmentDoctorInfo(
                                                doctor.getDepartment().getHeadDoctor().getId(),
                                                doctor.getDepartment().getHeadDoctor().getFirstName(),
                                                doctor.getDepartment().getHeadDoctor().getLastName()
                                        ) : new DepartmentDoctorInfo(
                                        null,
                                        null,
                                        null)
                        )
                ))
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
                        doctor.getRole(),
                        doctor.getSpecialization(),
                        new DoctorDepartmentInfo(
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName(),
                                doctor.getDepartment().getHeadDoctor() != null ?
                                        new DepartmentDoctorInfo(
                                                doctor.getDepartment().getHeadDoctor().getId(),
                                                doctor.getDepartment().getHeadDoctor().getFirstName(),
                                                doctor.getDepartment().getHeadDoctor().getLastName()
                                        ) : new DepartmentDoctorInfo(
                                        null,
                                        null,
                                        null)
                        )
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    // POST /api/doctors/add
    @PostMapping("/add")
    public ResponseEntity<DoctorResponseDTO> create(@RequestBody DoctorRequestDTO dto) {
        Department dept = departmentService.getDepartmentById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor's department could not be found"));

        Doctor toCreate = new Doctor(
                dto.getFirstName(),
                dto.getLastName(),
                dto.getDateOfBirth(),
                dto.getGender(),
                dto.getEmail(),
                dto.getMobile(),
                dto.getAddress(),
                dto.getRole(),
                dto.getSpecialization(),
                dept
        );

        Doctor created = doctorService.createDoctor(toCreate);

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
                        created.getRole(),
                        created.getSpecialization(),
                        new DoctorDepartmentInfo(
                                created.getDepartment().getId(),
                                created.getDepartment().getName(),
                                created.getDepartment().getHeadDoctor() != null ?
                                        new DepartmentDoctorInfo(
                                                created.getDepartment().getHeadDoctor().getId(),
                                                created.getDepartment().getHeadDoctor().getFirstName(),
                                                created.getDepartment().getHeadDoctor().getLastName()
                                        ) : new DepartmentDoctorInfo(
                                        null,
                                        null,
                                        null)
                        )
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
                        updated.getRole(),
                        updated.getSpecialization(),
                        new DoctorDepartmentInfo(
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName(),
                                doctor.getDepartment().getHeadDoctor() != null ?
                                        new DepartmentDoctorInfo(
                                                doctor.getDepartment().getHeadDoctor().getId(),
                                                doctor.getDepartment().getHeadDoctor().getFirstName(),
                                                doctor.getDepartment().getHeadDoctor().getLastName()
                                        ) : new DepartmentDoctorInfo(
                                        null,
                                        null,
                                        null)
                        )
                )
        );
    }

    // DELETE /api/doctors/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
