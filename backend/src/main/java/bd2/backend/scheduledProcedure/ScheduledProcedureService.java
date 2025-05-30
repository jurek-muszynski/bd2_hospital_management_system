package bd2.backend.scheduledProcedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ScheduledProcedureService {

    private final ScheduledProcedureRepository repo;

    @Autowired
    public ScheduledProcedureService(ScheduledProcedureRepository repo) {
        this.repo = repo;
    }

    public List<ScheduledProcedure> getAll() {
        return repo.findAll();
    }

    public Optional<ScheduledProcedure> getById(Long id) {
        return repo.findById(id);
    }

    public ScheduledProcedure create(ScheduledProcedure sp) {
        return repo.save(sp);
    }

    public ScheduledProcedure update(Long id, ScheduledProcedure details) {
        ScheduledProcedure sp = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ScheduledProcedure not found"));

        sp.setDate(details.getDate());
        sp.setStatus(details.getStatus());
        sp.setHospitalRoom(details.getHospitalRoom());
        sp.setMedicalProcedure(details.getMedicalProcedure());
        sp.setDoctor(details.getDoctor());
        sp.setPatient(details.getPatient());
        sp.setProcedureTime(details.getProcedureTime());

        return repo.save(sp);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ScheduledProcedure not found");
        }
        repo.deleteById(id);
    }
}
