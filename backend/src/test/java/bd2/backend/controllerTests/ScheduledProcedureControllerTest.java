package bd2.backend.controllerTests;

import bd2.backend.medicalProcedure.MedicalProcedure;
import bd2.backend.scheduledProcedure.ScheduledProcedure;
import bd2.backend.scheduledProcedure.ScheduledProcedureController;
import bd2.backend.scheduledProcedure.ScheduledProcedureService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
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

@WebMvcTest(ScheduledProcedureController.class)
@DisplayName("ScheduledProcedureController HTTP endpoints")
class ScheduledProcedureControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ScheduledProcedureService service;

    @Autowired
    private ObjectMapper objectMapper;

    private ScheduledProcedure testSP;
    private MedicalProcedure testMP;

    @BeforeEach
    void setUp() {
        // prepare MedicalProcedure
        testMP = new MedicalProcedure();
        ReflectionTestUtils.setField(testMP, "id", 7L);

        // prepare ScheduledProcedure
        testSP = new ScheduledProcedure();
        ReflectionTestUtils.setField(testSP, "id", 1L);
        testSP.setDate(LocalDate.of(2025, 6, 1));
        testSP.setStatus("S");
        testSP.setHospitalRoomId(5L);
        testSP.setMedicalProcedure(testMP);
        testSP.setDoctorId(3L);
        testSP.setPatientId(4L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/scheduledProcedures/all → return all procedures")
    void getAll_ShouldReturnAll() throws Exception {
        // another procedure with different MedicalProcedure
        MedicalProcedure otherMP = new MedicalProcedure();
        ReflectionTestUtils.setField(otherMP, "id", 8L);

        ScheduledProcedure other = new ScheduledProcedure();
        ReflectionTestUtils.setField(other, "id", 2L);
        other.setDate(LocalDate.of(2025, 6, 2));
        other.setStatus("C");
        other.setHospitalRoomId(6L);
        other.setMedicalProcedure(otherMP);
        other.setDoctorId(3L);
        other.setPatientId(4L);

        when(service.getAll()).thenReturn(Arrays.asList(testSP, other));

        mockMvc.perform(get("/api/scheduledProcedures/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/scheduledProcedures/get/{id} → return procedure by id")
    void getById_ShouldReturnCorrect() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testSP));

        mockMvc.perform(get("/api/scheduledProcedures/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.medicalProcedure.id").value(7))
                .andExpect(jsonPath("$.status").value("S"))
                .andExpect(jsonPath("$.hospitalRoomId").value(5))
                .andExpect(jsonPath("$.patientId").value(4));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/scheduledProcedures/add → create procedure")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(ScheduledProcedure.class))).thenReturn(testSP);

        mockMvc.perform(post("/api/scheduledProcedures/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testSP)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.medicalProcedure.id").value(7))
                .andExpect(jsonPath("$.hospitalRoomId").value(5));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/scheduledProcedures/update/{id} → update procedure")
    void update_ShouldReturnUpdated() throws Exception {
        MedicalProcedure updatedMP = new MedicalProcedure();
        ReflectionTestUtils.setField(updatedMP, "id", 9L);

        ScheduledProcedure updated = new ScheduledProcedure();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setDate(LocalDate.of(2025, 6, 3));
        updated.setStatus("C");
        updated.setHospitalRoomId(5L);
        updated.setMedicalProcedure(updatedMP);
        updated.setDoctorId(3L);
        updated.setPatientId(4L);

        when(service.update(eq(1L), any(ScheduledProcedure.class))).thenReturn(updated);

        mockMvc.perform(put("/api/scheduledProcedures/update/{id}", 1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.date").value("2025-06-03"))
                .andExpect(jsonPath("$.medicalProcedure.id").value(9))
                .andExpect(jsonPath("$.status").value("C"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/scheduledProcedures/delete/{id} → delete procedure")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/scheduledProcedures/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
