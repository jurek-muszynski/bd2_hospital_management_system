package bd2.backend.doctor;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentRepository;
import bd2.backend.shift.AvailableShiftDTO;
import bd2.backend.shift.Shift;
import bd2.backend.shift.ShiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private final DoctorRepository repo;
    private final DepartmentRepository departmentRepository;
    private final ShiftRepository shiftRepository;

    @Autowired
    public DoctorService(DoctorRepository repo, DepartmentRepository departmentRepository, ShiftRepository shiftRepository) {
        this.repo = repo;
        this.departmentRepository = departmentRepository;
        this.shiftRepository = shiftRepository;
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

    public List<DoctorWithShiftDTO> getAvailableDoctorsForToday() {
        return getAvailableDoctorsForDate(LocalDate.now());
    }

    public List<DoctorWithShiftDTO> getAvailableDoctorsForDate(LocalDate date) {
        List<Shift> shifts = shiftRepository.findAllByDate(date);
        return shifts.stream()
                .filter(shift -> shift.getTimeLeft() > 0)
                .map(shift -> new DoctorWithShiftDTO(
                        shift.getDoctor(),
                        new AvailableShiftDTO(shift.getDate(), shift.getTimeLeft())
                ))
                .collect(Collectors.toList());
    }

    public Shift setDoctorAvailability(Long doctorId, LocalDate date, boolean isAvailable) {
        Doctor doctor = repo.findById(doctorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));

        List<Shift> existingShifts = shiftRepository.findAllByDate(date).stream()
                .filter(shift -> shift.getDoctor().getId().equals(doctorId))
                .collect(Collectors.toList());

        Shift shift;
        if (existingShifts.isEmpty()) {
            // Create new shift with default timeLeft (8 hours for a full day)
            shift = new Shift(date, isAvailable ? 8.0f : 0.0f, doctor.getDepartment(), doctor);
        } else {
            shift = existingShifts.get(0);
            shift.setTimeLeft(isAvailable ? 8.0f : 0.0f);
        }

        return shiftRepository.save(shift);
    }
}
