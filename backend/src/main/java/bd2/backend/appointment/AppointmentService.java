package bd2.backend.appointment;


import bd2.backend.DTO.AppointmentReportDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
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

    public List<AppointmentReportDTO> getAppointmentsByPatientAndMonth(Long patientId, int year, int month) {
        List<Object[]> rawResults = repository.getAppointmentsByPatientAndMonthRaw(patientId, year, month);

        return rawResults.stream().map(row -> {
            AppointmentReportDTO dto = new AppointmentReportDTO();
            dto.setAppointmentId(((Number) row[0]).longValue());
            Date sqlDate = (Date) row[1];
            LocalDate appointmentDate = sqlDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            dto.setAppointmentDate(appointmentDate);
            dto.setAppointmentTime(((Number) row[2]).floatValue());
            dto.setReason((String) row[3]);
            dto.setStatus(((String) row[4]).charAt(0));
            dto.setDoctorId(((Number) row[5]).longValue());
            return dto;
        }).toList();
    }

}
