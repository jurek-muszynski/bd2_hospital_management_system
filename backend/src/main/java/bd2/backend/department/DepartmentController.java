package bd2.backend.department;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService service;

    @Autowired
    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // GET /api/departments/all
    @GetMapping("/all")
    public List<Department> getAll() {
        return service.getAllDepartments();
    }

    // GET /api/departments/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        return service.getDepartmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/departments/add
    @PostMapping("/add")
    public ResponseEntity<Department> create(@RequestBody Department department) {
        Department created = service.createDepartment(department);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/departments/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Department> update(@PathVariable Long id, @RequestBody Department department) {
        Department updated = service.updateDepartment(id, department);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/departments/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
