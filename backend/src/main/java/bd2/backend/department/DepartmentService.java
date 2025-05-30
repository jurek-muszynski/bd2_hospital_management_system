package bd2.backend.department;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorRepository;
import bd2.backend.location.Location;
import bd2.backend.location.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;
    private final LocationRepository locationRepository;
    private final DoctorRepository doctorRepository;

    @Autowired
    public DepartmentService(
            DepartmentRepository repo,
            LocationRepository locationRepository,
            DoctorRepository doctorRepository
    ) {
        this.repo = repo;
        this.locationRepository = locationRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return repo.findById(id);
    }

    public Department createDepartment(Department department) {
        if (department.getLocation() != null && department.getLocation().getId() != null) {
            Location location = locationRepository.findById(department.getLocation().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found"));
            department.setLocation(location);
        }

        if (department.getHeadDoctor() != null && department.getHeadDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(department.getHeadDoctor().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
            department.setHeadDoctor(doctor);
        }

        return repo.save(department);
    }

    public Department updateDepartment(Long id, Department details) {
        Department dept = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));

        if (details.getName() != null) {
            dept.setName(details.getName());
        }

        if (details.getPhoneNumber() != null) {
            dept.setPhoneNumber(details.getPhoneNumber());
        }

        if (details.getLocation() != null && details.getLocation().getId() != null) {
            Location location = locationRepository.findById(details.getLocation().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found"));
            dept.setLocation(location);
        }

        if (details.getHeadDoctor() != null && details.getHeadDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(details.getHeadDoctor().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
            dept.setHeadDoctor(doctor);
        }

        return repo.save(dept);
    }


    public void deleteDepartment(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found");
        }
        repo.deleteById(id);
    }
}
