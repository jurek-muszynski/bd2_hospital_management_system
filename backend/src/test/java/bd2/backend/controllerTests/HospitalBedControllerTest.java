// src/test/java/bd2/backend/controllerTests/HospitalBedControllerTest.java
package bd2.backend.controllerTests;

import bd2.backend.hospitalBed.HospitalBed;
import bd2.backend.hospitalBed.HospitalBedController;
import bd2.backend.hospitalBed.HospitalBedService;
import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.patient.Patient;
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

@WebMvcTest(HospitalBedController.class)
@DisplayName("HospitalBedController HTTP endpoints")
class HospitalBedControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockBean private HospitalBedService service;
    @Autowired private ObjectMapper objectMapper;

    private HospitalBed testBed;
    private HospitalRoom testRoom;
    private Patient testPatient;

    @BeforeEach
    void setUp() {
        testRoom = new HospitalRoom();
        ReflectionTestUtils.setField(testRoom, "id", 100L);

        testPatient = new Patient();
        ReflectionTestUtils.setField(testPatient, "id", 200L);

        testBed = new HospitalBed();
        ReflectionTestUtils.setField(testBed, "id", 1L);
        testBed.setIsOccupied("Y");
        testBed.setOccupiedFromDate(LocalDate.of(2025,5,1));
        testBed.setOccupiedToDate(LocalDate.of(2025,5,10));
        testBed.setHospitalRoom(testRoom);
        testBed.setPatient(testPatient);
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("GET /api/hospitalBeds/all → return all beds")
    void getAll_ShouldReturnAll() throws Exception {
        HospitalBed other = new HospitalBed();
        ReflectionTestUtils.setField(other, "id", 2L);
        when(service.getAll()).thenReturn(Arrays.asList(testBed, other));

        mockMvc.perform(get("/api/hospitalBeds/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("GET /api/hospitalBeds/get/{id} → return bed by id")
    void getById_ShouldReturnBed() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testBed));

        mockMvc.perform(get("/api/hospitalBeds/get/{id}",1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.id").value(100))
                .andExpect(jsonPath("$.patient.id").value(200))
                .andExpect(jsonPath("$.isOccupied").value("Y"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("POST /api/hospitalBeds/add → create bed")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(HospitalBed.class))).thenReturn(testBed);

        mockMvc.perform(post("/api/hospitalBeds/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testBed)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.id").value(100));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("PUT /api/hospitalBeds/update/{id} → update bed")
    void update_ShouldReturnUpdated() throws Exception {
        HospitalBed updated = new HospitalBed();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setIsOccupied("N");
        updated.setOccupiedFromDate(LocalDate.of(2025,5,2));
        updated.setOccupiedToDate(LocalDate.of(2025,5,12));
        updated.setHospitalRoom(testRoom);
        updated.setPatient(testPatient);

        when(service.update(eq(1L), any(HospitalBed.class))).thenReturn(updated);

        mockMvc.perform(put("/api/hospitalBeds/update/{id}",1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isOccupied").value("N"))
                .andExpect(jsonPath("$.occupiedToDate").value("2025-05-12"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("DELETE /api/hospitalBeds/delete/{id} → delete bed")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/hospitalBeds/delete/{id}",1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
