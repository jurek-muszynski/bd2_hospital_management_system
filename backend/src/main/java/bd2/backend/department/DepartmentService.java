package bd2.backend.department;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;

    @Autowired
    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return repo.findById(id);
    }

    public Department createDepartment(Department department) {
        return repo.save(department);
    }

    public Department updateDepartment(Long id, Department details) {
        Department dept = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));

        dept.setName(details.getName());
        dept.setPhoneNumber(details.getPhoneNumber());
        dept.setLocationId(details.getLocationId());
        dept.setHeadDoctor(details.getHeadDoctor());

        return repo.save(dept);
    }

    public void deleteDepartment(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found");
        }
        repo.deleteById(id);
    }
}
