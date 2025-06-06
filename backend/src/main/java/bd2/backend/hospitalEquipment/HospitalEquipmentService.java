package bd2.backend.hospitalEquipment;

import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalEquipmentService {

    private final HospitalEquipmentRepository repo;
    private final HospitalRoomRepository roomRepo;

    @Autowired
    public HospitalEquipmentService(HospitalEquipmentRepository repo,
                                    HospitalRoomRepository roomRepo) {
        this.repo = repo;
        this.roomRepo = roomRepo;
    }

    public List<HospitalEquipment> getAll() {
        return repo.findAll();
    }

    public Optional<HospitalEquipment> getById(Long id) {
        return repo.findById(id);
    }

    public HospitalEquipment create(HospitalEquipment eq) {
        HospitalRoom room = roomRepo.findById(eq.getHospitalRoom().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));

        eq.setHospitalRoom(room);
        return repo.save(eq);
    }

    public HospitalEquipment update(Long id, HospitalEquipment details) {
        HospitalEquipment eq = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found"));

        if (details.getName() != null) {
            eq.setName(details.getName());
        }
        if (details.getType() != null) {
            eq.setType(details.getType());
        }
        if (details.getIsUsed() != null) {
            eq.setIsUsed(details.getIsUsed());
        }
        if (details.getDescription() != null) {
            eq.setDescription(details.getDescription());
        }
        if (details.getLastMaintenanceDate() != null) {
            eq.setLastMaintenanceDate(details.getLastMaintenanceDate());
        }

        if (details.getHospitalRoom() != null && details.getHospitalRoom().getId() != null) {
            HospitalRoom room = roomRepo.findById(details.getHospitalRoom().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));
            eq.setHospitalRoom(room);
        }

        return repo.save(eq);
    }


    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found");
        }
        repo.deleteById(id);
    }
}
