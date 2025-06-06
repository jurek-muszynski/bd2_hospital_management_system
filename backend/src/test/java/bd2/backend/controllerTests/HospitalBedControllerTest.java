// src/test/java/bd2/backend/controllerTests/HospitalBedControllerTest.java
package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentService;
import bd2.backend.hospitalBed.*;
import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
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
    @MockBean private HospitalRoomService hospitalRoomService;
    @MockBean private PatientService patientService;
    @MockBean private DepartmentService departmentService;
    @Autowired private ObjectMapper objectMapper;

    private HospitalBed testBed;
    private HospitalRoom testRoom;
    private Department testDepartment;
    private Patient testPatient;
    private HospitalBedRequestDTO testRequestDTO;
    private HospitalBedResponseDTO testResponseDTO;

    @BeforeEach
    void setUp() {
        // Set up test department
        testDepartment = new Department();
        ReflectionTestUtils.setField(testDepartment, "id", 1L);
        testDepartment.setName("Cardiology");

        // Set up test room
        testRoom = new HospitalRoom();
        ReflectionTestUtils.setField(testRoom, "id", 1L);
        testRoom.setType("ICU");
        testRoom.setCapacity(2);
        testRoom.setFloor(3);
        testRoom.setDepartment(testDepartment);

        // Set up test patient
        testPatient = new Patient();
        ReflectionTestUtils.setField(testPatient, "id", 1L);
        testPatient.setFirstName("John");
        testPatient.setLastName("Doe");

        // Set up test bed
        testBed = new HospitalBed();
        ReflectionTestUtils.setField(testBed, "id", 1L);
        testBed.setIsOccupied("Y");
        testBed.setOccupiedFromDate(LocalDate.now());
        testBed.setOccupiedToDate(LocalDate.now().plusDays(1));
        testBed.setHospitalRoom(testRoom);
        testBed.setPatient(testPatient);

        // Set up test DTOs
        testRequestDTO = new HospitalBedRequestDTO(
                LocalDate.now(),
                LocalDate.now().plusDays(1),
                1L,
                1L
        );

        testResponseDTO = new HospitalBedResponseDTO(
                1L,
                LocalDate.now(),
                LocalDate.now().plusDays(1),
                new HospitalBedResponseDTO.HospitalRoomShortInfo(1L, "ICU", 3),
                new HospitalBedResponseDTO.PatientShortInfo(1L, "John", "Doe")
        );
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("GET /api/hospitalBeds/all → return all beds")
    void getAll_ShouldReturnAll() throws Exception {
        HospitalBed other = new HospitalBed();
        ReflectionTestUtils.setField(other, "id", 2L);
        other.setIsOccupied("N");
        other.setHospitalRoom(testRoom);
        other.setPatient(testPatient); // Set the patient for the second bed

        when(service.getAll()).thenReturn(Arrays.asList(testBed, other));

        mockMvc.perform(get("/api/hospitalBeds/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].hospitalRoom.id").value(1))
                .andExpect(jsonPath("$[0].hospitalRoom.type").value("ICU"))
                .andExpect(jsonPath("$[0].hospitalRoom.floor").value(3))
                .andExpect(jsonPath("$[0].patient.id").value(1))
                .andExpect(jsonPath("$[0].patient.firstName").value("John"))
                .andExpect(jsonPath("$[0].patient.lastName").value("Doe"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("GET /api/hospitalBeds/get/{id} → return bed by id")
    void getById_ShouldReturnBed() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testBed));

        mockMvc.perform(get("/api/hospitalBeds/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.type").value("ICU"))
                .andExpect(jsonPath("$.hospitalRoom.floor").value(3))
                .andExpect(jsonPath("$.patient.id").value(1))
                .andExpect(jsonPath("$.patient.firstName").value("John"))
                .andExpect(jsonPath("$.patient.lastName").value("Doe"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("POST /api/hospitalBeds/add → create bed")
    void create_ShouldReturnCreated() throws Exception {
        when(hospitalRoomService.getById(1L)).thenReturn(Optional.of(testRoom));
        when(patientService.getPatientById(1L)).thenReturn(Optional.of(testPatient));
        when(service.create(any(HospitalBed.class))).thenReturn(testBed);

        mockMvc.perform(post("/api/hospitalBeds/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.type").value("ICU"))
                .andExpect(jsonPath("$.hospitalRoom.floor").value(3))
                .andExpect(jsonPath("$.patient.id").value(1))
                .andExpect(jsonPath("$.patient.firstName").value("John"))
                .andExpect(jsonPath("$.patient.lastName").value("Doe"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("PUT /api/hospitalBeds/update/{id} → update bed")
    void update_ShouldReturnUpdated() throws Exception {
        // Create a complete update DTO with all required fields
        HospitalBedRequestDTO updateDTO = new HospitalBedRequestDTO(
                LocalDate.now().plusDays(1),
                LocalDate.now().plusDays(2),
                1L,
                1L
        );

        HospitalBed updated = new HospitalBed();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setIsOccupied("N");
        updated.setOccupiedFromDate(LocalDate.now().plusDays(1));
        updated.setOccupiedToDate(LocalDate.now().plusDays(2));
        updated.setHospitalRoom(testRoom);
        updated.setPatient(testPatient);

        when(service.getById(1L)).thenReturn(Optional.of(testBed));
        when(hospitalRoomService.getById(1L)).thenReturn(Optional.of(testRoom));
        when(patientService.getPatientById(1L)).thenReturn(Optional.of(testPatient));
        when(service.update(eq(1L), any(HospitalBed.class))).thenReturn(updated);

        mockMvc.perform(put("/api/hospitalBeds/update/{id}", 1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.hospitalRoom.id").value(1))
                .andExpect(jsonPath("$.hospitalRoom.type").value("ICU"))
                .andExpect(jsonPath("$.hospitalRoom.floor").value(3))
                .andExpect(jsonPath("$.patient.id").value(1))
                .andExpect(jsonPath("$.patient.firstName").value("John"))
                .andExpect(jsonPath("$.patient.lastName").value("Doe"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("DELETE /api/hospitalBeds/delete/{id} → delete bed")
    void delete_ShouldReturnNoContent() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testBed));
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/hospitalBeds/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
