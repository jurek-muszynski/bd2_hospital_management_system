package bd2.backend.department;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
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
                        dep.getLocation()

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
                    dep.getLocation());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/departments/add
    @PostMapping("/add")
    public ResponseEntity<DepartmentResponseDTO> create(@RequestBody Department department) {


        Department newDepartment = departmentService.createDepartment(department);

        return ResponseEntity.status(201).body(
                new DepartmentResponseDTO(
                        newDepartment.getId(),
                        newDepartment.getName(),
                        newDepartment.getPhoneNumber(),
                        newDepartment.getLocation()
        ));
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
                        updated.getLocation())
        );
    }

    // DELETE /api/departments/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
