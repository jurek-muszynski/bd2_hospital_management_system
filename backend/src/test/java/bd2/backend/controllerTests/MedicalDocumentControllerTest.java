package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.doctor.Doctor;
import bd2.backend.location.Location;
import bd2.backend.medicalDocument.MedicalDocument;
import bd2.backend.medicalDocument.MedicalDocumentController;
import bd2.backend.medicalDocument.MedicalDocumentResponseDTO;
import bd2.backend.medicalDocument.MedicalDocumentService;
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

@WebMvcTest(MedicalDocumentController.class)
@DisplayName("MedicalDocumentController HTTP endpoints")
public class MedicalDocumentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MedicalDocumentService service;

    @Autowired
    private ObjectMapper objectMapper;

    private MedicalDocument testDocument;
    private MedicalDocumentResponseDTO testDocumentDTO;

    @BeforeEach
    void setUp() {
        // Lokacja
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

        // Lekarz
        Doctor doctor = new Doctor("John", "Doe", LocalDate.of(1980, 1, 1), "M",
                "john.doe@example.com", "123456789", "Street 1", "oncologist", department);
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

        // Historia medyczna
        MedicalHistory history = new MedicalHistory(LocalDate.of(2024, 1, 1), patient);
        ReflectionTestUtils.setField(history, "id", 100L);

        testDocument = new MedicalDocument("MRI", "MRI scan content", LocalDate.now(),
                LocalDate.now().plusDays(30), history, doctor);
        ReflectionTestUtils.setField(testDocument, "id", 300L);

        testDocumentDTO = new MedicalDocumentResponseDTO(
            300L,
            "MRI",
            "MRI scan content",
            LocalDate.now(),
            LocalDate.now().plusDays(30),
            new MedicalDocumentResponseDTO.MedicalHistoryRef(100L),
            new MedicalDocumentResponseDTO.DoctorRef(1L)
        );
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medical-documents/all → returns all documents")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testDocumentDTO));

        mockMvc.perform(get("/api/medical-documents/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(300))
                .andExpect(jsonPath("$[0].type").value("MRI"))
                .andExpect(jsonPath("$[0].doctor.id").value(1))
                .andExpect(jsonPath("$[0].medicalHistory.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medical-documents/get/{id} → returns specific document")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(300L)).thenReturn(Optional.of(testDocumentDTO));

        mockMvc.perform(get("/api/medical-documents/get/{id}", 300L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(300))
                .andExpect(jsonPath("$.type").value("MRI"))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.medicalHistory.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/medical-documents/add → creates new document")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(MedicalDocument.class))).thenReturn(testDocumentDTO);

        mockMvc.perform(post("/api/medical-documents/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDocument)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(300))
                .andExpect(jsonPath("$.type").value("MRI"))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.medicalHistory.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/medical-documents/update/{id} → updates document")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(300L), any(MedicalDocument.class))).thenReturn(testDocumentDTO);

        mockMvc.perform(put("/api/medical-documents/update/{id}", 300L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDocument)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(300))
                .andExpect(jsonPath("$.type").value("MRI"))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.medicalHistory.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/medical-documents/delete/{id} → deletes document")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(300L);

        mockMvc.perform(delete("/api/medical-documents/delete/{id}", 300L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(300L);
    }
}
