package bd2.backend.appointment;


import bd2.backend.labTest.LabTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository repository;

    @Autowired
    public AppointmentService(AppointmentRepository repository){
        this.repository = repository;
    }

    public List<Appointment> getAll() {
        return repository.findAll();
    }

    public Optional<Appointment> getById(Long id) {
        return repository.findById(id);
    }

    public Appointment create(Appointment appointment) {
        return repository.save(appointment);
    }

    public Appointment update(Long id, Appointment updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setReason(updatedData.getReason());
            existing.setStatus(updatedData.getStatus());
            existing.setAppointmentDate(updatedData.getAppointmentDate());
            existing.setAppointmentTime(updatedData.getAppointmentTime());
            existing.setDoctor(updatedData.getDoctor());
            existing.setPatient(updatedData.getPatient());
            existing.setMedicalHistory(updatedData.getMedicalHistory());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Appointment not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
