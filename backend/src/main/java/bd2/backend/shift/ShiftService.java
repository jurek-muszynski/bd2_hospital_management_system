package bd2.backend.shift;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
            shift.setStartTime(updatedData.getStartTime());
            shift.setEndTime(updatedData.getEndTime());
            shift.setDepartmentId(updatedData.getDepartmentId());
            shift.setDoctor(updatedData.getDoctor()); //
            return repository.save(shift);
        }).orElseThrow(() -> new RuntimeException("Shift not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
