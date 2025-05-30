package bd2.backend.shift;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ShiftService {

    private final ShiftRepository repository;

    @Autowired
    public ShiftService(ShiftRepository repository) {
        this.repository = repository;
    }

    public List<Shift> getAll() {
        return repository.findAll();
    }

    public Optional<Shift> getById(Long id) {
        return repository.findById(id);
    }

    public Shift create(Shift shift) {
        return repository.save(shift);
    }

    public Shift update(Long id, Shift updatedData) {
        return repository.findById(id).map(shift -> {
            shift.setDate(updatedData.getDate());
            shift.setTimeLeft(updatedData.getTimeLeft());
            shift.setDepartment(updatedData.getDepartment());
            shift.setDoctor(updatedData.getDoctor()); //
            return repository.save(shift);
        }).orElseThrow(() -> new RuntimeException("Shift not found with id " + id));
    }

    public void delete(Long id) {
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
}
