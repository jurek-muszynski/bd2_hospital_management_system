package bd2.backend.hospitalRoom;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalRoomService {

    private final HospitalRoomRepository repo;
    private final DepartmentRepository departmentRepo;

    @Autowired
    public HospitalRoomService(HospitalRoomRepository repo,
                               DepartmentRepository departmentRepo) {
        this.repo = repo;
        this.departmentRepo = departmentRepo;
    }

    public List<HospitalRoom> getAll() {
        return repo.findAll();
    }

    public Optional<HospitalRoom> getById(Long id) {
        return repo.findById(id);
    }

    public HospitalRoom create(HospitalRoom room) {
        Department dept = departmentRepo.findById(room.getDepartment().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));

        room.setDepartment(dept);
        return repo.save(room);
    }

    public HospitalRoom update(Long id, HospitalRoom details) {
        HospitalRoom room = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));

        if (details.getType() != null) {
            room.setType(details.getType());
        }
        if (details.getCapacity() != null) {
            room.setCapacity(details.getCapacity());
        }
        if (details.getFloor() != null) {
            room.setFloor(details.getFloor());
        }
        if (details.getIsOccupied() != null) {
            room.setIsOccupied(details.getIsOccupied());
        }

        if (details.getDepartment() != null && details.getDepartment().getId() != null) {
            Department dept = departmentRepo.findById(details.getDepartment().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
            room.setDepartment(dept);
        }

        return repo.save(room);
    }


    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found");
        }
        repo.deleteById(id);
    }
}
