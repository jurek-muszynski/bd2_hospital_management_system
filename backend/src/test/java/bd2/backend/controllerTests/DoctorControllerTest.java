package bd2.backend.controllerTests;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorController;
import bd2.backend.doctor.DoctorService;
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
@WebMvcTest(DoctorController.class)
@DisplayName("DoctorController HTTP endpoints")
class DoctorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DoctorService doctorService;

    @Autowired
    private ObjectMapper objectMapper;

    private Doctor testDoctor;

    @BeforeEach
    void setUp() {
        // Create a fully-populated Doctor instance
        testDoctor = new Doctor(
                "Alice",
                "Smith",
                LocalDate.of(1980, 5, 15),
                "F",
                "alice.smith@example.com",
                "+48123456789",
                "123 Main St",
                "Doctor",
                "Cardiology",
                42L
        );
        // set private id field via reflection
        ReflectionTestUtils.setField(testDoctor, "id", 1L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/doctors → return all doctors")
    void getAllDoctors_ShouldReturnAll() throws Exception {
        when(doctorService.getAllDoctors())
                .thenReturn(Arrays.asList(testDoctor, new Doctor()));

        mockMvc.perform(get("/api/doctors"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/doctors/{id} → return doctor by id")
    void getDoctorById_ShouldReturnDoctor() throws Exception {
        when(doctorService.getDoctorById(1L))
                .thenReturn(Optional.of(testDoctor));

        mockMvc.perform(get("/api/doctors/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Alice"))
                .andExpect(jsonPath("$.specialization").value("Cardiology"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/doctors → create new doctor")
    void createDoctor_ShouldReturnCreatedDoctor() throws Exception {
        when(doctorService.createDoctor(any(Doctor.class))).thenReturn(testDoctor);

        mockMvc.perform(post("/api/doctors")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDoctor)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.lastName").value("Smith"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/doctors/{id} → update doctor")
    void updateDoctor_ShouldReturnUpdatedDoctor() throws Exception {
        Doctor updated = new Doctor(
                "Alice",
                "Johnson",
                LocalDate.of(1980, 5, 15),
                "F",
                "alice.johnson@example.com",
                "+48123456789",
                "123 Main St",
                "Doctor",
                "Cardiology",
                42L
        );
        ReflectionTestUtils.setField(updated, "id", 1L);
        when(doctorService.updateDoctor(eq(1L), any(Doctor.class))).thenReturn(updated);

        mockMvc.perform(put("/api/doctors/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Johnson"))
                .andExpect(jsonPath("$.email").value("alice.johnson@example.com"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/doctors/{id} → delete doctor")
    void deleteDoctor_ShouldReturnNoContent() throws Exception {
        doNothing().when(doctorService).deleteDoctor(1L);

        mockMvc.perform(delete("/api/doctors/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());
        verify(doctorService).deleteDoctor(1L);
    }
}
