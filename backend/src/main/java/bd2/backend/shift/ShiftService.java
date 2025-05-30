package bd2.backend.shift;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentService;
import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ShiftService {

    private final ShiftRepository repository;
    private final DepartmentService departmentService;
    private final DoctorService doctorService;

    @Autowired
    public ShiftService(ShiftRepository repository,
                        DepartmentService departmentService,
                        DoctorService doctorService) {
        this.repository = repository;
        this.departmentService = departmentService;
        this.doctorService = doctorService;
    }

    public List<Shift> getAll() {
        return repository.findAll();
    }

    public Optional<Shift> getById(Long id) {
        return repository.findById(id);
    }

    public Shift create(Shift shift) {
        // Pobieramy Department po id
        Long departmentId = shift.getDepartment() != null ? shift.getDepartment().getId() : null;
        if (departmentId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department ID must be provided");
        }
        Department department = departmentService.getDepartmentById(departmentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
        shift.setDepartment(department);

        // Pobieramy Doctor po id
        Long doctorId = shift.getDoctor() != null ? shift.getDoctor().getId() : null;
        if (doctorId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor ID must be provided");
        }
        Doctor doctor = doctorService.getDoctorById(doctorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
        shift.setDoctor(doctor);

        return repository.save(shift);
    }

    public Shift update(Long id, Shift updatedData) {
        return repository.findById(id).map(shift -> {
            if (updatedData.getDate() != null) {
                shift.setDate(updatedData.getDate());
            }
            if (updatedData.getTimeLeft() != null) {
                shift.setTimeLeft(updatedData.getTimeLeft());
            }

            // Department
            if (updatedData.getDepartment() != null) {
                Long departmentId = updatedData.getDepartment().getId();
                if (departmentId == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department ID must be provided");
                }
                Department department = departmentService.getDepartmentById(departmentId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
                shift.setDepartment(department);
            }

            // Doctor
            if (updatedData.getDoctor() != null) {
                Long doctorId = updatedData.getDoctor().getId();
                if (doctorId == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor ID must be provided");
                }
                Doctor doctor = doctorService.getDoctorById(doctorId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
                shift.setDoctor(doctor);
            }

            return repository.save(shift);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Shift not found with id " + id));
    }


    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Shift not found");
        }
        repository.deleteById(id);
    }

    public List<ShiftReportDTO> getShiftReportsByDate(LocalDate date) {
        List<Shift> shifts = repository.findAllByDate(date);

        return shifts.stream().map(shift -> {
            String firstName = shift.getDoctor().getFirstName();
            String lastName = shift.getDoctor().getLastName();
            Float timeLeft = shift.getTimeLeft();

            return new ShiftReportDTO(firstName, lastName, timeLeft);
        }).toList();
    }

    public List<AvailableShiftDTO> getAvailableShiftsForDoctor(Long doctorId) {
        List<Object[]> rawResults = repository.getAvailableShiftsRaw(doctorId);
        return rawResults.stream().map(row -> new AvailableShiftDTO(
                ((java.sql.Date) row[0]).toLocalDate(),
                ((Number) row[1]).floatValue()
        )).toList();
    }

}
