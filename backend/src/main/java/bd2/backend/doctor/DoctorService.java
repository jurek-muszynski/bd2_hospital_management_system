package bd2.backend.doctor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository repo;

    @Autowired
    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }

    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return repo.findById(id);
    }

    public Doctor createDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor details) {
        Doctor doc = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));

        doc.setFirstName(details.getFirstName());
        doc.setLastName(details.getLastName());
        doc.setDateOfBirth(details.getDateOfBirth());
        doc.setGender(details.getGender());
        doc.setEmail(details.getEmail());
        doc.setMobile(details.getMobile());
        doc.setAddress(details.getAddress());
        doc.setRole(details.getRole());
        doc.setSpecialization(details.getSpecialization());
        doc.setDepartmentId(details.getDepartmentId());

        return repo.save(doc);
    }

    public void deleteDoctor(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found");
        }
        repo.deleteById(id);
    }
}
