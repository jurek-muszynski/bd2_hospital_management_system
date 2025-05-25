// src/main/java/bd2/backend/hospitalroom/HospitalRoomService.java
package bd2.backend.hospitalRoom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalRoomService {

    private final HospitalRoomRepository repo;

    @Autowired
    public HospitalRoomService(HospitalRoomRepository repo) {
        this.repo = repo;
    }

    public List<HospitalRoom> getAll() {
        return repo.findAll();
    }

    public Optional<HospitalRoom> getById(Long id) {
        return repo.findById(id);
    }

    public HospitalRoom create(HospitalRoom room) {
        return repo.save(room);
    }

    public HospitalRoom update(Long id, HospitalRoom details) {
        HospitalRoom room = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));
        room.setType(details.getType());
        room.setCapacity(details.getCapacity());
        room.setFloor(details.getFloor());
        room.setIsOccupied(details.getIsOccupied());
        room.setDepartment(details.getDepartment());
        return repo.save(room);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found");
        }
        repo.deleteById(id);
    }
}
