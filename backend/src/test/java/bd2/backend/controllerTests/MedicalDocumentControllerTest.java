package bd2.backend.controllerTests;

import bd2.backend.doctor.Doctor;
import bd2.backend.medicalDocument.MedicalDocument;
import bd2.backend.medicalDocument.MedicalDocumentController;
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

    @BeforeEach
    void setUp() {
        Doctor doctor = new Doctor("House", "Gregory", LocalDate.of(1970, 1, 1), "M",
                "house@example.com", "123456789", "Princeton Street", "Doctor", "diagnostician", 10000L);
        ReflectionTestUtils.setField(doctor, "id", 1L);

        Patient patient = new Patient("Wilson", "James", LocalDate.of(1980, 5, 5), "M",
                "wilson@example.com", "987654321", "Hospital Rd", "Patient", 5000L);
        ReflectionTestUtils.setField(patient, "id", 2L);

        MedicalHistory history = new MedicalHistory(LocalDate.of(2023, 1, 1), LocalDate.of(2023, 12, 31), doctor, patient);
        ReflectionTestUtils.setField(history, "id", 3L);

        testDocument = new MedicalDocument("MRI", "MRI scan content", LocalDate.now(),
                LocalDate.now().plusDays(30), patient, history, doctor);
        ReflectionTestUtils.setField(testDocument, "id", 300L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medical-documents/all → returns all documents")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testDocument, new MedicalDocument()));

        mockMvc.perform(get("/api/medical-documents/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medical-documents/get/{id} → returns specific document")
    void getById_ShouldReturnOne() throws Exception {
        when(service.getById(300L)).thenReturn(Optional.of(testDocument));

        mockMvc.perform(get("/api/medical-documents/get/{id}", 300L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(300))
                .andExpect(jsonPath("$.type").value("MRI"))
                .andExpect(jsonPath("$.doctor.id").value(1))
                .andExpect(jsonPath("$.patient.id").value(2))
                .andExpect(jsonPath("$.medicalHistory.id").value(3));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/medical-documents/add → creates new document")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(MedicalDocument.class))).thenReturn(testDocument);

        mockMvc.perform(post("/api/medical-documents/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDocument)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(300))
                .andExpect(jsonPath("$.type").value("MRI"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/medical-documents/update/{id} → updates document")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(300L), any(MedicalDocument.class))).thenReturn(testDocument);

        mockMvc.perform(put("/api/medical-documents/update/{id}", 300L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDocument)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(300));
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
