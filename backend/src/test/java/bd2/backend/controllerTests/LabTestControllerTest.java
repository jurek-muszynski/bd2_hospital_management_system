package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.doctor.Doctor;
import bd2.backend.labTest.LabTest;
import bd2.backend.labTest.LabTestController;
import bd2.backend.labTest.LabTestResponseDTO;
import bd2.backend.labTest.LabTestService;
import bd2.backend.location.Location;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.patient.Patient;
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

@WebMvcTest(LabTestController.class)
@DisplayName("LabTestController HTTP endpoints")
public class LabTestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LabTestService service;

    @Autowired
    private ObjectMapper objectMapper;

    private LabTest testLab;
    private LabTestResponseDTO testLabDTO;

    @BeforeEach
    void setUp() {
        Location location = new Location();
        ReflectionTestUtils.setField(location, "id", 10L);

        // Head Doctor
        Doctor headDoctor = new Doctor();
        ReflectionTestUtils.setField(headDoctor, "id", 999L);
        headDoctor.setFirstName("Head");
        headDoctor.setLastName("Doctor");
        headDoctor.setDateOfBirth(LocalDate.of(1970, 1, 1));
        headDoctor.setGender("M");
        headDoctor.setEmail("head.doctor@example.com");
        headDoctor.setMobile("000111222");
        headDoctor.setAddress("HQ");
        headDoctor.setSpecialization("management");

        // Departament
        Department department = new Department("Oncology", "123456789", location);
        ReflectionTestUtils.setField(department, "id", 3L);

        Doctor doctor = new Doctor("House", "Gregory", LocalDate.of(1970, 1, 1), "M",
                "house@example.com", "123456789", "Princeton Street", "diagnostician", department);
        ReflectionTestUtils.setField(doctor, "id", 1L);

        // Pacjent
        Patient patient = new Patient();
        ReflectionTestUtils.setField(patient, "id", 2L);
        patient.setFirstName("Jane");
        patient.setLastName("Smith");
        patient.setDateOfBirth(LocalDate.of(1990, 2, 2));
        patient.setGender("F");
        patient.setEmail("jane.smith@example.com");
        patient.setMobile("987654321");
        patient.setAddress("Street 2");

        MedicalHistory history = new MedicalHistory(LocalDate.of(2023, 1, 1), patient);
        ReflectionTestUtils.setField(history, "id", 3L);

        testLab = new LabTest("Blood", LocalDate.now(), LocalDate.now().plusDays(1), "All normal", 'A', doctor, history);
        ReflectionTestUtils.setField(testLab, "id", 100L);

        testLabDTO = new LabTestResponseDTO(100L, "Blood", LocalDate.now(), LocalDate.now().plusDays(1),
            "All normal", 'A', new LabTestResponseDTO.DoctorRef(1L), new LabTestResponseDTO.MedicalHistoryRef(3L));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/lab-test/all → returns all lab tests")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testLabDTO, new LabTestResponseDTO()));

        mockMvc.perform(get("/api/lab-test/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(100))
                .andExpect(jsonPath("$[0].testType").value("Blood"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/lab-test/get/{id} → returns specific lab test")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(100L)).thenReturn(Optional.of(testLabDTO));

        mockMvc.perform(get("/api/lab-test/get/{id}", 100L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.testType").value("Blood"))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.medicalHistory.id").value(3));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/lab-test/add → creates new lab test")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(LabTest.class))).thenReturn(testLabDTO);

        ReflectionTestUtils.setField(testLab, "id", 100L);
        testLab.setMedicalHistory(null);

        System.out.println("Final JSON:\n" + objectMapper.writeValueAsString(testLab));

        mockMvc.perform(post("/api/lab-test/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testLab)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.testType").value("Blood"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/lab-test/update/{id} → updates lab test")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(100L), any(LabTest.class))).thenReturn(testLabDTO);

        ReflectionTestUtils.setField(testLab, "id", 100L);
        testLab.setMedicalHistory(null);

        mockMvc.perform(put("/api/lab-test/update/{id}", 100L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testLab)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.testType").value("Blood"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/lab-test/delete/{id} → deletes lab test")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(100L);

        mockMvc.perform(delete("/api/lab-test/delete/{id}", 100L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(100L);
    }
}
