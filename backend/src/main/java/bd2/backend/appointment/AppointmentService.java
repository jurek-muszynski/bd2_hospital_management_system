package bd2.backend.appointment;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorRepository;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.medicalHistory.MedicalHistoryRepository;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientRepository;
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
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final MedicalHistoryRepository medicalHistoryRepository;

    @Autowired
    public AppointmentService(AppointmentRepository repository,
                              DoctorRepository doctorRepository,
                              PatientRepository patientRepository,
                              MedicalHistoryRepository medicalHistoryRepository) {
        this.repository = repository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.medicalHistoryRepository = medicalHistoryRepository;
    }

    public List<Appointment> getAll() {
        return repository.findAll();
    }

    public Optional<Appointment> getById(Long id) {
        return repository.findById(id);
    }

    public Appointment create(Appointment appointment) {
        // Ustawienia relacji po ID, jeśli zostały podane
        if (appointment.getDoctor() != null && appointment.getDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(appointment.getDoctor().getId())
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));
            appointment.setDoctor(doctor);
        }

        if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
            Patient patient = patientRepository.findById(appointment.getPatient().getId())
                    .orElseThrow(() -> new RuntimeException("Patient not found"));
            appointment.setPatient(patient);
        }

        if (appointment.getMedicalHistory() != null && appointment.getMedicalHistory().getId() != null) {
            MedicalHistory history = medicalHistoryRepository.findById(appointment.getMedicalHistory().getId())
                    .orElseThrow(() -> new RuntimeException("Medical history not found"));
            appointment.setMedicalHistory(history);
        }

        return repository.save(appointment);
    }

    public Appointment update(Long id, Appointment updatedData) {
        return repository.findById(id).map(existing -> {
            existing.setReason(updatedData.getReason());
            existing.setStatus(updatedData.getStatus());
            existing.setAppointmentDate(updatedData.getAppointmentDate());
            existing.setAppointmentTime(updatedData.getAppointmentTime());

            if (updatedData.getDoctor() != null && updatedData.getDoctor().getId() != null) {
                Doctor doctor = doctorRepository.findById(updatedData.getDoctor().getId())
                        .orElseThrow(() -> new RuntimeException("Doctor not found"));
                existing.setDoctor(doctor);
            }

            if (updatedData.getPatient() != null && updatedData.getPatient().getId() != null) {
                Patient patient = patientRepository.findById(updatedData.getPatient().getId())
                        .orElseThrow(() -> new RuntimeException("Patient not found"));
                existing.setPatient(patient);
            }

            if (updatedData.getMedicalHistory() != null && updatedData.getMedicalHistory().getId() != null) {
                MedicalHistory history = medicalHistoryRepository.findById(updatedData.getMedicalHistory().getId())
                        .orElseThrow(() -> new RuntimeException("Medical history not found"));
                existing.setMedicalHistory(history);
            }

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
