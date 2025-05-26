package bd2.backend.medicalProcedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalProcedureService {

    private final MedicalProcedureRepository repo;

    @Autowired
    public MedicalProcedureService(MedicalProcedureRepository repo) {
        this.repo = repo;
    }

    public List<MedicalProcedure> getAll() {
        return repo.findAll();
    }

    public Optional<MedicalProcedure> getById(Long id) {
        return repo.findById(id);
    }

    public MedicalProcedure create(MedicalProcedure mp) {
        return repo.save(mp);
    }

    public MedicalProcedure update(Long id, MedicalProcedure details) {
        MedicalProcedure mp = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalProcedure not found"));

        mp.setName(details.getName());
        mp.setDescription(details.getDescription());
        mp.setCost(details.getCost());
        mp.setDuration(details.getDuration());

        return repo.save(mp);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalProcedure not found");
        }
        repo.deleteById(id);
    }
}
