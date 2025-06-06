package bd2.backend.scheduledProcedure;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomService;
import bd2.backend.medicalProcedure.MedicalProcedure;
import bd2.backend.medicalProcedure.MedicalProcedureService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ScheduledProcedureService {

    private final ScheduledProcedureRepository repo;
    private final HospitalRoomService hospitalRoomService;
    private final MedicalProcedureService medicalProcedureService;
    private final DoctorService doctorService;
    private final PatientService patientService;

    @Autowired
    public ScheduledProcedureService(ScheduledProcedureRepository repo,
                                     HospitalRoomService hospitalRoomService,
                                     MedicalProcedureService medicalProcedureService,
                                     DoctorService doctorService,
                                     PatientService patientService) {
        this.repo = repo;
        this.hospitalRoomService = hospitalRoomService;
        this.medicalProcedureService = medicalProcedureService;
        this.doctorService = doctorService;
        this.patientService = patientService;
    }

    public List<ScheduledProcedure> getAll() {
        return repo.findAll();
    }

    public Optional<ScheduledProcedure> getById(Long id) {
        return repo.findById(id);
    }

    public ScheduledProcedure create(ScheduledProcedure sp) {
        // Pobieramy i ustawiamy HospitalRoom
        Long roomId = sp.getHospitalRoom() != null ? sp.getHospitalRoom().getId() : null;
        if (roomId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "HospitalRoom ID must be provided");
        }
        HospitalRoom room = hospitalRoomService.getById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));
        sp.setHospitalRoom(room);

        // Pobieramy i ustawiamy MedicalProcedure
        Long procedureId = sp.getMedicalProcedure() != null ? sp.getMedicalProcedure().getId() : null;
        if (procedureId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "MedicalProcedure ID must be provided");
        }
        MedicalProcedure procedure = medicalProcedureService.getById(procedureId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalProcedure not found"));
        sp.setMedicalProcedure(procedure);

        // Pobieramy i ustawiamy Doctor
        Long doctorId = sp.getDoctor() != null ? sp.getDoctor().getId() : null;
        if (doctorId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor ID must be provided");
        }
        Doctor doctor = doctorService.getDoctorById(doctorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
        sp.setDoctor(doctor);

        // Pobieramy i ustawiamy Patient
        Long patientId = sp.getPatient() != null ? sp.getPatient().getId() : null;
        if (patientId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID must be provided");
        }
        Patient patient = patientService.getPatientById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
        sp.setPatient(patient);

        return repo.save(sp);
    }

    public ScheduledProcedure update(Long id, ScheduledProcedure details) {
        ScheduledProcedure sp = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ScheduledProcedure not found"));

        if (details.getDate() != null) {
            sp.setDate(details.getDate());
        }
        if (details.getStatus() != null) {
            sp.setStatus(details.getStatus());
        }
        if (details.getProcedureTime() != null) {
            sp.setProcedureTime(details.getProcedureTime());
        }

        // HospitalRoom
        if (details.getHospitalRoom() != null) {
            Long roomId = details.getHospitalRoom().getId();
            if (roomId == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "HospitalRoom ID must be provided");
            }
            HospitalRoom room = hospitalRoomService.getById(roomId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "HospitalRoom not found"));
            sp.setHospitalRoom(room);
        }

        // MedicalProcedure
        if (details.getMedicalProcedure() != null) {
            Long procedureId = details.getMedicalProcedure().getId();
            if (procedureId == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "MedicalProcedure ID must be provided");
            }
            MedicalProcedure procedure = medicalProcedureService.getById(procedureId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MedicalProcedure not found"));
            sp.setMedicalProcedure(procedure);
        }

        // Doctor
        if (details.getDoctor() != null) {
            Long doctorId = details.getDoctor().getId();
            if (doctorId == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor ID must be provided");
            }
            Doctor doctor = doctorService.getDoctorById(doctorId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
            sp.setDoctor(doctor);
        }

        // Patient
        if (details.getPatient() != null) {
            Long patientId = details.getPatient().getId();
            if (patientId == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient ID must be provided");
            }
            Patient patient = patientService.getPatientById(patientId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
            sp.setPatient(patient);
        }

        return repo.save(sp);
    }


    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ScheduledProcedure not found");
        }
        repo.deleteById(id);
    }
}
