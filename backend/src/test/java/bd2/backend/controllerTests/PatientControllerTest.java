package bd2.backend.controllerTests;

import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientController;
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
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ContextConfiguration(classes = bd2.backend.BackendApplication.class)
@WebMvcTest(PatientController.class)
@DisplayName("PatientController HTTP endpoints")
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService patientService;

    @Autowired
    private ObjectMapper objectMapper;

    private Patient testPatient;

    @BeforeEach
    void setUp() {
        testPatient = new Patient(
                "John",
                "Doe",
                LocalDate.of(1990, 3, 10),
                "M",
                "john.doe@example.com",
                "+48111222333",
                "456 Side St",
                "Patient",
                1001L
        );
        ReflectionTestUtils.setField(testPatient, "id", 1L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/patients → return all patients")
    void getAllPatients_ShouldReturnAll() throws Exception {
        when(patientService.getAllPatients()).thenReturn(Arrays.asList(testPatient, new Patient()));

        mockMvc.perform(get("/api/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/patients/{id} → return patient by id")
    void getPatientById_ShouldReturnPatient() throws Exception {
        when(patientService.getPatientById(1L)).thenReturn(Optional.of(testPatient));

        mockMvc.perform(get("/api/patients/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.medicalHistoryId").value(1001L));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/patients → create new patient")
    void createPatient_ShouldReturnCreatedPatient() throws Exception {
        when(patientService.createPatient(any(Patient.class))).thenReturn(testPatient);

        mockMvc.perform(post("/api/patients")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testPatient)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.lastName").value("Doe"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/patients/{id} → update patient")
    void updatePatient_ShouldReturnUpdatedPatient() throws Exception {
        Patient updated = new Patient(
                "John",
                "Smith",
                LocalDate.of(1990, 3, 10),
                "M",
                "john.smith@example.com",
                "+48111222333",
                "456 Side St",
                "Patient",
                1002L
        );
        ReflectionTestUtils.setField(updated, "id", 1L);
        when(patientService.updatePatient(eq(1L), any(Patient.class))).thenReturn(updated);

        mockMvc.perform(put("/api/patients/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.email").value("john.smith@example.com"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/patients/{id} → delete patient")
    void deletePatient_ShouldReturnNoContent() throws Exception {
        doNothing().when(patientService).deletePatient(1L);

        mockMvc.perform(delete("/api/patients/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(patientService).deletePatient(1L);
    }
}
