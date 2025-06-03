package bd2.backend.department;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorDepartmentInfo;
import bd2.backend.doctor.DoctorService;
import bd2.backend.location.Location;
import bd2.backend.location.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    private final LocationService locationService;
    private final DoctorService doctorService;

    @Autowired
    public DepartmentController(DepartmentService departmentService, LocationService locationService, DoctorService doctorService) {
        this.departmentService = departmentService;
        this.locationService = locationService;
        this.doctorService = doctorService;
    }

    // GET /api/departments/all
    @GetMapping("/all")
    public List<DepartmentResponseDTO> getAll() {
        List <Department> departments = departmentService.getAllDepartments();

        return departments.stream()
                .map(dep -> new DepartmentResponseDTO(
                        dep.getId(),
                        dep.getName(),
                        dep.getPhoneNumber(),
                        dep.getLocation(),
                        dep.getHeadDoctor() != null ?
                            new DepartmentDoctorInfo(
                                dep.getHeadDoctor().getId(),
                                dep.getHeadDoctor().getFirstName(),
                                dep.getHeadDoctor().getLastName()) :
                            new DepartmentDoctorInfo(null, null, null)
                )).toList();
    }

    // GET /api/departments/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<DepartmentResponseDTO> getById(@PathVariable Long id) {
        Optional<Department> department = departmentService.getDepartmentById(id);

        if (department.isPresent()) {
            Department dep = department.get();
            DepartmentResponseDTO response = new DepartmentResponseDTO(
                    dep.getId(),
                    dep.getName(),
                    dep.getPhoneNumber(),
                    dep.getLocation(),
                    dep.getHeadDoctor() != null ?
                        new DepartmentDoctorInfo(
                            dep.getHeadDoctor().getId(),
                            dep.getHeadDoctor().getFirstName(),
                            dep.getHeadDoctor().getLastName()) :
                        new DepartmentDoctorInfo(null, null, null));
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/departments/add
    @PostMapping("/add")
    public ResponseEntity<DepartmentResponseDTO> create(@RequestBody DepartmentRequestDTO department) {
        Location location = locationService.getLocationById(department.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found"));
        Doctor headDoctor = department.getHeadDoctorId() != null ?
                doctorService.getDoctorById(department.getHeadDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Head Doctor not found")) : null;

        Department newDepartment = new Department(department.getName(),
                                                  department.getPhoneNumber(),
                                                  location,
                                                  headDoctor);

        departmentService.createDepartment(newDepartment);

        return ResponseEntity.status(201).body(
                new DepartmentResponseDTO(
                        newDepartment.getId(),
                        newDepartment.getName(),
                        newDepartment.getPhoneNumber(),
                        newDepartment.getLocation(),
                        newDepartment.getHeadDoctor() != null ?
                            new DepartmentDoctorInfo(
                                newDepartment.getHeadDoctor().getId(),
                                newDepartment.getHeadDoctor().getFirstName(),
                                newDepartment.getHeadDoctor().getLastName()) :
                            new DepartmentDoctorInfo(null, null, null))
        );
    }

    // PUT /api/departments/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<DepartmentResponseDTO> update(@PathVariable Long id, @RequestBody Department department) {
        Department updated = departmentService.updateDepartment(id, department);

        return ResponseEntity.ok(
                new DepartmentResponseDTO(
                        updated.getId(),
                        updated.getName(),
                        updated.getPhoneNumber(),
                        updated.getLocation(),
                        updated.getHeadDoctor() != null ?
                            new DepartmentDoctorInfo(
                                updated.getHeadDoctor().getId(),
                                updated.getHeadDoctor().getFirstName(),
                                updated.getHeadDoctor().getLastName()) :
                            new DepartmentDoctorInfo(null, null, null))
        );
    }

    // DELETE /api/departments/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
