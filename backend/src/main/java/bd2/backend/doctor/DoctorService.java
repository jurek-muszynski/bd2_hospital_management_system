package bd2.backend.doctor;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository repo;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public DoctorService(DoctorRepository repo, DepartmentRepository departmentRepository) {
        this.repo = repo;
        this.departmentRepository = departmentRepository;
    }

    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return repo.findById(id);
    }

    public Doctor createDoctor(Doctor doctor) {
        if (doctor.getDepartment() != null && doctor.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(doctor.getDepartment().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department not found"));
            doctor.setDepartment(dept);
        } else {
            doctor.setDepartment(null);
        }

        return repo.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor details) {
        Doctor doc = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));

        if (details.getFirstName() != null) doc.setFirstName(details.getFirstName());
        if (details.getLastName() != null) doc.setLastName(details.getLastName());
        if (details.getDateOfBirth() != null) doc.setDateOfBirth(details.getDateOfBirth());
        if (details.getGender() != null) doc.setGender(details.getGender());
        if (details.getEmail() != null) doc.setEmail(details.getEmail());
        if (details.getMobile() != null) doc.setMobile(details.getMobile());
        if (details.getAddress() != null) doc.setAddress(details.getAddress());
        if (details.getRole() != null) doc.setRole(details.getRole());
        if (details.getSpecialization() != null) doc.setSpecialization(details.getSpecialization());

        if (details.getDepartment() != null) {
            if (details.getDepartment().getId() != null) {
                Department dept = departmentRepository.findById(details.getDepartment().getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department not found"));
                doc.setDepartment(dept);
            } else {
                doc.setDepartment(null);
            }
        }


        return repo.save(doc);
    }

    public void deleteDoctor(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found");
        }
        repo.deleteById(id);
    }
}
