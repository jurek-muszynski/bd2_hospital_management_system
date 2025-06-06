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
import bd2.backend.scheduledProcedure.ScheduledProcedureRequestDTO;
import bd2.backend.scheduledProcedure.ScheduledProcedureResponseDTO;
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

    private ScheduledProcedure testSP;
    private MedicalProcedure testMP;
    private HospitalRoom testRoom;
    private Doctor testDoctor;
    private Patient testPatient;
    private Department testDepartment;
    private ScheduledProcedureRequestDTO testRequestDTO;

    @BeforeEach
    void setUp() {
        // prepare dependencies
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

        // prepare ScheduledProcedure
        testSP = new ScheduledProcedure();
        ReflectionTestUtils.setField(testSP, "id", 1L);
        testSP.setDate(LocalDate.of(2025, 6, 1));
        testSP.setStatus("S");
        testSP.setHospitalRoom(testRoom);
        testSP.setMedicalProcedure(testMP);
        testSP.setDoctor(testDoctor);
        testSP.setPatient(testPatient);
        testSP.setProcedureTime(3f);

        // prepare RequestDTO
        testRequestDTO = new ScheduledProcedureRequestDTO(
            LocalDate.of(2025, 6, 1),
            'S',
            3f,
            5L, // hospitalRoomId
            7L, // medicalProcedureId
            3L, // doctorId
            4L  // patientId
        );

        // Mock service responses
        when(doctorService.getDoctorById(3L)).thenReturn(Optional.of(testDoctor));
        when(patientService.getPatientById(4L)).thenReturn(Optional.of(testPatient));
        when(hospitalRoomService.getById(5L)).thenReturn(Optional.of(testRoom));
        when(medicalProcedureService.getById(7L)).thenReturn(Optional.of(testMP));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/scheduledProcedures/all → return all procedures")
    void getAll_ShouldReturnAll() throws Exception {
        // another procedure with different MedicalProcedure
        Department otherDepartment = new Department();
        ReflectionTestUtils.setField(otherDepartment, "id", 2L);
        otherDepartment.setName("Other Department");

        HospitalRoom otherRoom = new HospitalRoom();
        ReflectionTestUtils.setField(otherRoom, "id", 6L);
        otherRoom.setDepartment(otherDepartment);

        MedicalProcedure otherMP = new MedicalProcedure();
        ReflectionTestUtils.setField(otherMP, "id", 8L);
        otherMP.setName("Other Procedure");
        otherMP.setDescription("Other Description");
        otherMP.setCost(new BigDecimal("200.00"));
        otherMP.setDuration(90.0);

        Doctor otherDoctor = new Doctor();
        ReflectionTestUtils.setField(otherDoctor, "id", 3L);
        Patient otherPatient = new Patient();
        ReflectionTestUtils.setField(otherPatient, "id", 4L);

        ScheduledProcedure other = new ScheduledProcedure();
        ReflectionTestUtils.setField(other, "id", 2L);
        other.setDate(LocalDate.of(2025, 6, 2));
        other.setStatus("C");
        other.setHospitalRoom(otherRoom);
        other.setMedicalProcedure(otherMP);
        other.setDoctor(otherDoctor);
        other.setPatient(otherPatient);
        other.setProcedureTime(2f);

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
                .andExpect(jsonPath("$.hospitalRoom.id").value(5))
                .andExpect(jsonPath("$.doctor.id").value(3))
                .andExpect(jsonPath("$.patient.id").value(4))
                .andExpect(jsonPath("$.procedureTime").value(3f));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/scheduledProcedures/add → create procedure")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(ScheduledProcedure.class))).thenReturn(testSP);

        mockMvc.perform(post("/api/scheduledProcedures/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.medicalProcedure.id").value(7))
                .andExpect(jsonPath("$.hospitalRoom.id").value(5))
                .andExpect(jsonPath("$.doctor.id").value(3))
                .andExpect(jsonPath("$.patient.id").value(4))
                .andExpect(jsonPath("$.procedureTime").value(3f));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/scheduledProcedures/update/{id} → update procedure")
    void update_ShouldReturnUpdated() throws Exception {
        HospitalRoom updatedRoom = new HospitalRoom();
        ReflectionTestUtils.setField(updatedRoom, "id", 5L);
        updatedRoom.setDepartment(testDepartment);

        MedicalProcedure updatedMP = new MedicalProcedure();
        ReflectionTestUtils.setField(updatedMP, "id", 9L);
        updatedMP.setName("Updated Procedure");
        updatedMP.setDescription("Updated Description");
        updatedMP.setCost(new BigDecimal("300.00"));
        updatedMP.setDuration(120.0);

        Doctor updatedDoctor = new Doctor();
        ReflectionTestUtils.setField(updatedDoctor, "id", 3L);
        Patient updatedPatient = new Patient();
        ReflectionTestUtils.setField(updatedPatient, "id", 4L);

        ScheduledProcedure updated = new ScheduledProcedure();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setDate(LocalDate.of(2025, 6, 3));
        updated.setStatus("C");
        updated.setHospitalRoom(updatedRoom);
        updated.setMedicalProcedure(updatedMP);
        updated.setDoctor(updatedDoctor);
        updated.setPatient(updatedPatient);
        updated.setProcedureTime(4f);

        ScheduledProcedureRequestDTO updatedDTO = new ScheduledProcedureRequestDTO(
            LocalDate.of(2025, 6, 3),
            'C',
            4f,
            5L, // hospitalRoomId
            9L, // medicalProcedureId
            3L, // doctorId
            4L  // patientId
        );

        when(service.update(eq(1L), any(ScheduledProcedure.class))).thenReturn(updated);
        when(medicalProcedureService.getById(9L)).thenReturn(Optional.of(updatedMP));

        mockMvc.perform(put("/api/scheduledProcedures/update/{id}", 1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updatedDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.medicalProcedure.id").value(9))
                .andExpect(jsonPath("$.status").value("C"))
                .andExpect(jsonPath("$.hospitalRoom.id").value(5))
                .andExpect(jsonPath("$.doctor.id").value(3))
                .andExpect(jsonPath("$.patient.id").value(4))
                .andExpect(jsonPath("$.procedureTime").value(4f));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/scheduledProcedures/delete/{id} → delete procedure")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/scheduledProcedures/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service, times(1)).delete(1L);
    }
}
