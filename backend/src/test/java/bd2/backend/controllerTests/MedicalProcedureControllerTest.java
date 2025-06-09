package bd2.backend.controllerTests;

import bd2.backend.medicalProcedure.MedicalProcedure;
import bd2.backend.medicalProcedure.MedicalProcedureController;
import bd2.backend.medicalProcedure.MedicalProcedureResponseDTO;
import bd2.backend.medicalProcedure.MedicalProcedureService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;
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

    @InjectMocks
    private MedicalProcedureController controller;

    private MedicalProcedure procedure;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        procedure = new MedicalProcedure();
        ReflectionTestUtils.setField(procedure, "id", 1L);
        procedure.setName("X-Ray");
        procedure.setDescription("Digital X-Ray procedure");
        procedure.setCost(new BigDecimal("150.00"));
        procedure.setDuration(30.0);
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medicalProcedures/all → return all")
    void getAll_ShouldReturnAll() throws Exception {
        MedicalProcedure other = new MedicalProcedure("MRI","Magnetic Resonance",
                new BigDecimal("500.00"),1.0);
        ReflectionTestUtils.setField(other, "id", 8L);

        when(service.getAll())
                .thenReturn(Arrays.asList(procedure, other));

        mockMvc.perform(get("/api/medicalProcedures/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medicalProcedures/get/{id} → return one")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(procedure));

        mockMvc.perform(get("/api/medicalProcedures/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("X-Ray"))
                .andExpect(jsonPath("$.cost").value(150.00));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/medicalProcedures/add → create")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(MedicalProcedure.class))).thenReturn(procedure);

        mockMvc.perform(post("/api/medicalProcedures/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(procedure)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.description").value("Digital X-Ray procedure"));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/medicalProcedures/update/{id} → update")
    void update_ShouldReturnUpdated() throws Exception {
        MedicalProcedure updated = new MedicalProcedure("X-Ray","Updated",
                new BigDecimal("200.00"),0.75);
        ReflectionTestUtils.setField(updated, "id", 1L);

        when(service.update(eq(1L), any(MedicalProcedure.class)))
                .thenReturn(updated);

        mockMvc.perform(put("/api/medicalProcedures/update/{id}", 1L)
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
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/medicalProcedures/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
