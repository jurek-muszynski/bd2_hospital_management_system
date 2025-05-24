package bd2.backend.controllerTests;

import bd2.backend.medicalProcedure.MedicalProcedure;
import bd2.backend.medicalProcedure.MedicalProcedureController;
import bd2.backend.medicalProcedure.MedicalProcedureService;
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

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MedicalProcedureController.class)
@DisplayName("MedicalProcedureController HTTP endpoints")
class MedicalProcedureControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockBean private MedicalProcedureService service;
    @Autowired private ObjectMapper objectMapper;

    private MedicalProcedure testMP;

    @BeforeEach
    void setUp() {
        testMP = new MedicalProcedure("X-Ray", "Radiology exam",
                new BigDecimal("150.00"), 0.5);
        ReflectionTestUtils.setField(testMP, "id", 7L);
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medicalProcedures/all → return all")
    void getAll_ShouldReturnAll() throws Exception {
        MedicalProcedure other = new MedicalProcedure("MRI","Magnetic Resonance",
                new BigDecimal("500.00"),1.0);
        ReflectionTestUtils.setField(other, "id", 8L);

        when(service.getAll())
                .thenReturn(Arrays.asList(testMP, other));

        mockMvc.perform(get("/api/medicalProcedures/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medicalProcedures/get/{id} → return one")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(7L)).thenReturn(Optional.of(testMP));

        mockMvc.perform(get("/api/medicalProcedures/get/{id}", 7L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.name").value("X-Ray"))
                .andExpect(jsonPath("$.cost").value(150.00));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/medicalProcedures/add → create")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(MedicalProcedure.class))).thenReturn(testMP);

        mockMvc.perform(post("/api/medicalProcedures/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testMP)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.description").value("Radiology exam"));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/medicalProcedures/update/{id} → update")
    void update_ShouldReturnUpdated() throws Exception {
        MedicalProcedure updated = new MedicalProcedure("X-Ray","Updated",
                new BigDecimal("200.00"),0.75);
        ReflectionTestUtils.setField(updated, "id", 7L);

        when(service.update(eq(7L), any(MedicalProcedure.class)))
                .thenReturn(updated);

        mockMvc.perform(put("/api/medicalProcedures/update/{id}", 7L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cost").value(200.00))
                .andExpect(jsonPath("$.duration").value(0.75));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/medicalProcedures/delete/{id} → delete")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(7L);

        mockMvc.perform(delete("/api/medicalProcedures/delete/{id}", 7L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(7L);
    }
}
