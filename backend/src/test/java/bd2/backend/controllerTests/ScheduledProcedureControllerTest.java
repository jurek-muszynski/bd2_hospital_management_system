package bd2.backend.controllerTests;

import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.hospitalRoom.HospitalRoom;
import bd2.backend.hospitalRoom.HospitalRoomService;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientService;
import bd2.backend.medicalProcedure.MedicalProcedure;
import bd2.backend.medicalProcedure.MedicalProcedureService;
import bd2.backend.department.Department;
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
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ScheduledProcedureController.class)
@DisplayName("ScheduledProcedureController HTTP endpoints")
class ScheduledProcedureControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ScheduledProcedureService scheduledProcedureService;

    @MockBean
    private DoctorService doctorService;

    @MockBean
    private PatientService patientService;

    @MockBean
    private HospitalRoomService hospitalRoomService;

    @MockBean
    private MedicalProcedureService medicalProcedureService;

    @Autowired
    private ObjectMapper objectMapper;

    private ScheduledProcedure procedure;
    private MedicalProcedure testMP;
    private HospitalRoom testRoom;
    private Doctor testDoctor;
    private Patient testPatient;
    private Department testDepartment;

    @BeforeEach
    void setUp() {
        testDepartment = new Department();
        ReflectionTestUtils.setField(testDepartment, "id", 1L);
        testDepartment.setName("Test Department");

        testRoom = new HospitalRoom();
        ReflectionTestUtils.setField(testRoom, "id", 5L);
        testRoom.setDepartment(testDepartment);

        testMP = new MedicalProcedure();
        ReflectionTestUtils.setField(testMP, "id", 7L);
        testMP.setName("Test Procedure");
        testMP.setDescription("Test Description");
        testMP.setCost(new BigDecimal("100.00"));
        testMP.setDuration(60.0);

        testDoctor = new Doctor();
        ReflectionTestUtils.setField(testDoctor, "id", 3L);

        testPatient = new Patient();
        ReflectionTestUtils.setField(testPatient, "id", 4L);

        procedure = new ScheduledProcedure();
        ReflectionTestUtils.setField(procedure, "id", 1L);
        procedure.setDate(LocalDate.now());
        procedure.setStatus("S");
        procedure.setProcedureTime(1.5f);
        procedure.setHospitalRoom(testRoom);
        procedure.setDoctor(testDoctor);
        procedure.setPatient(testPatient);
        procedure.setMedicalProcedure(testMP);

        when(doctorService.getDoctorById(3L)).thenReturn(Optional.of(testDoctor));
        when(patientService.getPatientById(4L)).thenReturn(Optional.of(testPatient));
        when(hospitalRoomService.getById(5L)).thenReturn(Optional.of(testRoom));
        when(medicalProcedureService.getById(7L)).thenReturn(Optional.of(testMP));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/scheduledProcedures/all → return all procedures")
    void getAll_ShouldReturnListOfProcedures() throws Exception {
        // Arrange
        when(scheduledProcedureService.getAll()).thenReturn(Arrays.asList(procedure));

        // Act & Assert
        mockMvc.perform(get("/api/scheduledProcedures/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].status").value("S"));

        verify(scheduledProcedureService, times(1)).getAll();
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/scheduledProcedures/get/{id} → return procedure by id")
    void getById_ShouldReturnProcedure() throws Exception {
        // Arrange
        when(scheduledProcedureService.getById(1L)).thenReturn(Optional.of(procedure));

        // Act & Assert
        mockMvc.perform(get("/api/scheduledProcedures/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("S"));

        verify(scheduledProcedureService, times(1)).getById(1L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/scheduledProcedures/add → create procedure")
    void create_ShouldReturnCreatedProcedure() throws Exception {
        // Arrange
        when(scheduledProcedureService.create(any(ScheduledProcedure.class))).thenReturn(procedure);

        // Act & Assert
        mockMvc.perform(post("/api/scheduledProcedures/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(procedure)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("S"));

        verify(scheduledProcedureService, times(1)).create(any(ScheduledProcedure.class));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/scheduledProcedures/update/{id} → update procedure")
    void update_ShouldReturnUpdatedProcedure() throws Exception {
        // Arrange
        when(scheduledProcedureService.update(eq(1L), any(ScheduledProcedure.class))).thenReturn(procedure);

        // Act & Assert
        mockMvc.perform(put("/api/scheduledProcedures/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(procedure)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("S"));

        verify(scheduledProcedureService, times(1)).update(eq(1L), any(ScheduledProcedure.class));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/scheduledProcedures/delete/{id} → delete procedure")
    void delete_ShouldReturnOk() throws Exception {
        // Act & Assert
        mockMvc.perform(delete("/api/scheduledProcedures/delete/1"))
                .andExpect(status().isOk());

        verify(scheduledProcedureService, times(1)).delete(1L);
    }
}
