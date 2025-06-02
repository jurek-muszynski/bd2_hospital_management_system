package bd2.backend.department;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.location.Location;
import bd2.backend.location.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<Department> getAll() {
        return departmentService.getAllDepartments();
    }

    // GET /api/departments/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/departments/add
    @PostMapping("/add")
    public ResponseEntity<Department> create(@RequestBody DepartmentDTO department) {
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

        return ResponseEntity.status(201).body(newDepartment);
    }

    // PUT /api/departments/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Department> update(@PathVariable Long id, @RequestBody Department department) {
        Department updated = departmentService.updateDepartment(id, department);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/departments/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
