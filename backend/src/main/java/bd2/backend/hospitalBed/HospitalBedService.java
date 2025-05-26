// src/main/java/bd2/backend/hospitalbed/HospitalBedService.java
package bd2.backend.hospitalBed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalBedService {

    private final HospitalBedRepository repo;

    @Autowired
    public HospitalBedService(HospitalBedRepository repo) {
        this.repo = repo;
    }

    public List<HospitalBed> getAll() {
        return repo.findAll();
    }

    public Optional<HospitalBed> getById(Long id) {
        return repo.findById(id);
    }

    public HospitalBed create(HospitalBed bed) {
        return repo.save(bed);
    }

    public HospitalBed update(Long id, HospitalBed details) {
        HospitalBed bed = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalBed not found"));
        bed.setIsOccupied(details.getIsOccupied());
        bed.setOccupiedFromDate(details.getOccupiedFromDate());
        bed.setOccupiedToDate(details.getOccupiedToDate());
        bed.setHospitalRoom(details.getHospitalRoom());
        bed.setPatient(details.getPatient());
        return repo.save(bed);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalBed not found");
        }
        repo.deleteById(id);
    }
}
