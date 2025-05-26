package bd2.backend.controllerTests;

import bd2.backend.diagnosis.Diagnosis;
import bd2.backend.diagnosis.DiagnosisController;
import bd2.backend.diagnosis.DiagnosisService;
import bd2.backend.doctor.Doctor;
import bd2.backend.department.Department;
import bd2.backend.location.Location;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.patient.Patient;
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

@WebMvcTest(DiagnosisController.class)
@DisplayName("DiagnosisController HTTP endpoints")
public class DiagnosisControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DiagnosisService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Diagnosis testDiagnosis;

    @BeforeEach
    void setUp() {
        // Lokacja
        Location location = new Location();
        ReflectionTestUtils.setField(location, "id", 10L);


        // Head Doctor
        Doctor headDoctor = new Doctor();
        ReflectionTestUtils.setField(headDoctor, "id", 999L);
        headDoctor.setFirstName("Head");
        headDoctor.setLastName("Doctor");
        headDoctor.setDateOfBirth(LocalDate.of(1970, 1, 1));
        headDoctor.setGender("M");
        headDoctor.setEmail("head.doctor@example.com");
        headDoctor.setMobile("000111222");
        headDoctor.setAddress("HQ");
        headDoctor.setRole("Doctor");
        headDoctor.setSpecialization("management");

        // Departament
        Department department = new Department("Oncology", "123456789", location, headDoctor);
        ReflectionTestUtils.setField(department, "id", 3L);

        // Lekarz
        Doctor doctor = new Doctor("John", "Doe", LocalDate.of(1980, 1, 1), "M",
                "john.doe@example.com", "123456789", "Street 1", "Doctor", "oncologist", department);
        ReflectionTestUtils.setField(doctor, "id", 1L);

        // Pacjent
        Patient patient = new Patient();
        ReflectionTestUtils.setField(patient, "id", 2L);
        patient.setFirstName("Jane");
        patient.setLastName("Smith");
        patient.setDateOfBirth(LocalDate.of(1990, 2, 2));
        patient.setGender("F");
        patient.setEmail("jane.smith@example.com");
        patient.setMobile("987654321");
        patient.setAddress("Street 2");
        patient.setRole("Patient");

        // Historia medyczna
        MedicalHistory history = new MedicalHistory(LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31), doctor, patient);
        ReflectionTestUtils.setField(history, "id", 100L);
        patient.setMedicalHistory(history);

        // Diagnoza
        testDiagnosis = new Diagnosis("Cancer stage 2", doctor, patient, history);
        ReflectionTestUtils.setField(testDiagnosis, "id", 500L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/diagnoses/all → returns all diagnoses")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testDiagnosis, new Diagnosis()));

        mockMvc.perform(get("/api/diagnoses/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/diagnoses/get/{id} → returns specific diagnosis")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(500L)).thenReturn(Optional.of(testDiagnosis));

        mockMvc.perform(get("/api/diagnoses/get/{id}", 500L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(500))
                .andExpect(jsonPath("$.description").value("Cancer stage 2"))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.patient.id").value(2));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/diagnoses/add → creates new diagnosis")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(Diagnosis.class))).thenReturn(testDiagnosis);

        mockMvc.perform(post("/api/diagnoses/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDiagnosis)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(500));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/diagnoses/update/{id} → updates existing diagnosis")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(500L), any(Diagnosis.class))).thenReturn(testDiagnosis);

        mockMvc.perform(put("/api/diagnoses/update/{id}", 500L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDiagnosis)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(500));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/diagnoses/delete/{id} → deletes diagnosis")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(500L);

        mockMvc.perform(delete("/api/diagnoses/delete/{id}", 500L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(500L);
    }
}
