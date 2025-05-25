// src/test/java/bd2/backend/controllerTests/HospitalEquipmentControllerTest.java
package bd2.backend.controllerTests;

import bd2.backend.hospitalEquipment.HospitalEquipment;
import bd2.backend.hospitalEquipment.HospitalEquipmentController;
import bd2.backend.hospitalEquipment.HospitalEquipmentService;
import bd2.backend.hospitalRoom.HospitalRoom;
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

@WebMvcTest(HospitalEquipmentController.class)
@DisplayName("HospitalEquipmentController HTTP endpoints")
class HospitalEquipmentControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockBean private HospitalEquipmentService service;
    @Autowired private ObjectMapper objectMapper;

    private HospitalEquipment testEq;
    private HospitalRoom testRoom;

    @BeforeEach
    void setUp() {
        testRoom = new HospitalRoom();
        ReflectionTestUtils.setField(testRoom, "id", 10L);

        testEq = new HospitalEquipment(
                "X-Ray Machine",
                "Imaging",
                "Y",
                "High-res X-ray scanner",
                LocalDate.of(2025, 5, 1),
                testRoom
        );
        ReflectionTestUtils.setField(testEq, "id", 1L);
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/hospitalEquipments/all → return all equipment")
    void getAll_ShouldReturnAll() throws Exception {
        HospitalEquipment other = new HospitalEquipment();
        ReflectionTestUtils.setField(other, "id", 2L);
        other.setHospitalRoom(testRoom);

        when(service.getAll()).thenReturn(Arrays.asList(testEq, other));

        mockMvc.perform(get("/api/hospitalEquipments/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/hospitalEquipments/get/{id} → return one")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testEq));

        mockMvc.perform(get("/api/hospitalEquipments/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("X-Ray Machine"))
                .andExpect(jsonPath("$.hospitalRoom.id").value(10))
                .andExpect(jsonPath("$.isUsed").value("Y"));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/hospitalEquipments/add → create")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(HospitalEquipment.class))).thenReturn(testEq);

        mockMvc.perform(post("/api/hospitalEquipments/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testEq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.id").value(10))
                .andExpect(jsonPath("$.type").value("Imaging"));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/hospitalEquipments/update/{id} → update")
    void update_ShouldReturnUpdated() throws Exception {
        HospitalEquipment updated = new HospitalEquipment(
                "X-Ray Machine",
                "Imaging",
                "N",
                "High-res X-ray scanner",
                LocalDate.of(2025, 5, 1),
                testRoom
        );
        ReflectionTestUtils.setField(updated, "id", 1L);
        when(service.update(eq(1L), any(HospitalEquipment.class))).thenReturn(updated);

        mockMvc.perform(put("/api/hospitalEquipments/update/{id}", 1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isUsed").value("N"))
                .andExpect(jsonPath("$.hospitalRoom.id").value(10));
    }

    @Test @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/hospitalEquipments/delete/{id} → delete")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/hospitalEquipments/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
