package bd2.backend.controllerTests;

import bd2.backend.appointment.Appointment;
import bd2.backend.appointment.AppointmentController;
import bd2.backend.appointment.AppointmentRequestDTO;
import bd2.backend.appointment.AppointmentService;
import bd2.backend.department.Department;
import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.location.Location;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.medicalHistory.MedicalHistoryService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AppointmentController.class)
@DisplayName("AppointmentController HTTP endpoints")
public class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AppointmentService appointmentService;

    @MockBean
    private DoctorService doctorService;

    @MockBean
    private MedicalHistoryService medicalHistoryService;

    @MockBean
    private PatientService patientService;

    @Autowired
    private ObjectMapper objectMapper;

    private Appointment testAppointment;

    @BeforeEach
    void setUp() {
        // Location
        Location location = new Location();
        ReflectionTestUtils.setField(location, "id", 10L);

        // Temporary head doctor (to fulfill Department dependency)
        Doctor headDoctor = new Doctor();
        ReflectionTestUtils.setField(headDoctor, "id", 99L);

        // Department
        Department department = new Department("Diagnostics", "123-456-789", location, headDoctor);
        ReflectionTestUtils.setField(department, "id", 20L);

        // Proper doctor with Department
        Doctor doctor = new Doctor("House", "Gregory", LocalDate.of(1970, 1, 1), "M",
                "house@example.com", "123456789", "Princeton Street", "Doctor", "diagnostician", department);
        ReflectionTestUtils.setField(doctor, "id", 1L);

        // Patient stub (needs to be initialized first to use in MedicalHistory)
        Patient patient = new Patient();
        ReflectionTestUtils.setField(patient, "id", 2L);

        // MedicalHistory
        MedicalHistory history = new MedicalHistory(LocalDate.of(2023, 1, 1), LocalDate.of(2023, 12, 31), doctor, patient);
        ReflectionTestUtils.setField(history, "id", 3L);

        // Now that history is built, assign it to the patient
        patient.setFirstName("Wilson");
        patient.setLastName("James");
        patient.setDateOfBirth(LocalDate.of(1980, 5, 5));
        patient.setGender("M");
        patient.setEmail("wilson@example.com");
        patient.setMobile("987654321");
        patient.setAddress("Hospital Rd");
        patient.setRole("Patient");
        patient.setMedicalHistory(history);

        // Appointment
        testAppointment = new Appointment("Checkup", 'P', LocalDate.of(2025, 6, 1), 10.5f, doctor, patient, history);
        ReflectionTestUtils.setField(testAppointment, "id", 200L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/appointment/all → returns all appointments")
    void getAll_ShouldReturnAll() throws Exception {
        when(appointmentService.getAll()).thenReturn(Arrays.asList(testAppointment));

        mockMvc.perform(get("/api/appointment/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/appointment/get/{id} → returns specific appointment")
    void getById_ShouldReturnOne() throws Exception {
        when(appointmentService.getById(200L)).thenReturn(Optional.of(testAppointment));

        mockMvc.perform(get("/api/appointment/get/{id}", 200L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(200))
                .andExpect(jsonPath("$.reason").value("Checkup"))
                .andExpect(jsonPath("$.status").value("P"))
                .andExpect(jsonPath("$.appointmentDate").value("2025-06-01"))
                .andExpect(jsonPath("$.appointmentTime").value(10.5))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.patient.id").value(2))
                .andExpect(jsonPath("$.medicalHistory").value(3));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/appointment/add → creates new appointment")
    void createAppointment_ShouldReturnCreated() throws Exception {
        when(doctorService.getDoctorById(1L)).thenReturn(Optional.of(testAppointment.getDoctor()));
        when(patientService.getPatientById(2L)).thenReturn(Optional.of(testAppointment.getPatient()));
        when(medicalHistoryService.getById(3L)).thenReturn(Optional.of(testAppointment.getMedicalHistory()));
        when(appointmentService.create(any(Appointment.class))).thenReturn(testAppointment);

        String appointmentJson = objectMapper.writeValueAsString(
                new AppointmentRequestDTO(
                        testAppointment.getReason(),
                        testAppointment.getStatus(),
                        testAppointment.getAppointmentDate(),
                        testAppointment.getDoctor().getId(),
                        testAppointment.getPatient().getId(),
                        testAppointment.getMedicalHistory() != null ? testAppointment.getMedicalHistory().getId() : null
                )
        );

        mockMvc.perform(post("/api/appointment/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(appointmentJson))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(200))
                .andExpect(jsonPath("$.reason").value("Checkup"))
                .andExpect(jsonPath("$.status").value("P"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/appointment/update/{id} → updates appointment")
    void updateAppointment_ShouldReturnUpdated() throws Exception {
        when(appointmentService.update(eq(200L), any(Appointment.class))).thenReturn(testAppointment);

        String appointmentJson = objectMapper.writeValueAsString(testAppointment);

        mockMvc.perform(put("/api/appointment/update/{id}", 200L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(appointmentJson))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(200))
                .andExpect(jsonPath("$.reason").value("Checkup"))
                .andExpect(jsonPath("$.status").value("P"));
    }


    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/appointment/delete/{id} → deletes appointment")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(appointmentService).delete(200L);

        mockMvc.perform(delete("/api/appointment/delete/{id}", 200L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(appointmentService).delete(200L);
    }
}
