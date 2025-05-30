package bd2.backend.hospitalBed;

import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomRepository;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalBedService {

    private final HospitalBedRepository bedRepository;
    private final HospitalRoomRepository roomRepository;
    private final PatientRepository patientRepository;

    @Autowired
    public HospitalBedService(
            HospitalBedRepository bedRepository,
            HospitalRoomRepository roomRepository,
            PatientRepository patientRepository
    ) {
        this.bedRepository = bedRepository;
        this.roomRepository = roomRepository;
        this.patientRepository = patientRepository;
    }

    public List<HospitalBed> getAll() {
        return bedRepository.findAll();
    }

    public Optional<HospitalBed> getById(Long id) {
        return bedRepository.findById(id);
    }

    public HospitalBed create(HospitalBed bed) {
        HospitalRoom room = roomRepository.findById(bed.getHospitalRoom().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));

        Patient patient = patientRepository.findById(bed.getPatient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        bed.setHospitalRoom(room);
        bed.setPatient(patient);

        return bedRepository.save(bed);
    }

    public HospitalBed update(Long id, HospitalBed details) {
        HospitalBed bed = bedRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalBed not found"));

        if (details.getIsOccupied() != null) {
            bed.setIsOccupied(details.getIsOccupied());
        }
        if (details.getOccupiedFromDate() != null) {
            bed.setOccupiedFromDate(details.getOccupiedFromDate());
        }
        if (details.getOccupiedToDate() != null) {
            bed.setOccupiedToDate(details.getOccupiedToDate());
        }

        if (details.getHospitalRoom() != null && details.getHospitalRoom().getId() != null) {
            HospitalRoom room = roomRepository.findById(details.getHospitalRoom().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));
            bed.setHospitalRoom(room);
        }

        if (details.getPatient() != null && details.getPatient().getId() != null) {
            Patient patient = patientRepository.findById(details.getPatient().getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
            bed.setPatient(patient);
        }

        return bedRepository.save(bed);
    }


    public void delete(Long id) {
        if (!bedRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalBed not found");
        }
        bedRepository.deleteById(id);
    }
}
