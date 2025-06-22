package bd2.backend.controllerTests;

import bd2.backend.billing.Billing;
import bd2.backend.billing.BillingController;
import bd2.backend.billing.BillingResponseDTO;
import bd2.backend.billing.BillingService;
import bd2.backend.doctor.Doctor;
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

@WebMvcTest(BillingController.class)
@DisplayName("BillingController HTTP endpoints")
public class BillingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BillingService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Billing testBilling;
    private BillingResponseDTO testBillingDTO;

    @BeforeEach
    void setUp() {
        // Lekarz (może być pusty, tylko do MedicalHistory)
        Doctor doctor = new Doctor();
        ReflectionTestUtils.setField(doctor, "id", 10L);

        // Pacjent tymczasowy (potrzebny do utworzenia MedicalHistory)
        Patient patient = new Patient();
        ReflectionTestUtils.setField(patient, "id", 1L);

        // Historia medyczna
        MedicalHistory history = new MedicalHistory(
                LocalDate.of(2023, 1, 1),
                patient
        );
        ReflectionTestUtils.setField(history, "id", 2002L);

        // Ustawienie historii w pacjencie
        patient.setFirstName("Alice");
        patient.setLastName("Smith");
        patient.setDateOfBirth(LocalDate.of(1985, 1, 15));
        patient.setGender("F");
        patient.setEmail("alice@example.com");
        patient.setMobile("+48123456789");
        patient.setAddress("Main St 1");

        // Faktura
        testBilling = new Billing(
                1500, 'P', LocalDate.of(2024, 4, 20), patient
        );
        ReflectionTestUtils.setField(testBilling, "id", 100L);

        // DTO dla faktury
        testBillingDTO = new BillingResponseDTO(
            100L,
            1500,
            'P',
            LocalDate.of(2024, 4, 20),
            new BillingResponseDTO.PatientRef(1L)
        );
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/billings/all → returns all billings")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testBillingDTO, new BillingResponseDTO()));

        mockMvc.perform(get("/api/billings/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/billings/get/{id} → returns specific billing")
    void getById_ShouldReturnBilling() throws Exception {
        when(service.getById(100L)).thenReturn(Optional.of(testBillingDTO));

        mockMvc.perform(get("/api/billings/get/{id}", 100L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.totalAmount").value(1500))
                .andExpect(jsonPath("$.paymentStatus").value("P"))
                .andExpect(jsonPath("$.patient.id").value(1));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/billings/add → creates new billing")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(Billing.class))).thenReturn(testBillingDTO);

        mockMvc.perform(post("/api/billings/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testBilling)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.totalAmount").value(1500))
                .andExpect(jsonPath("$.paymentStatus").value("P"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/billings/update/{id} → updates existing billing")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(100L), any(Billing.class))).thenReturn(testBillingDTO);

        mockMvc.perform(put("/api/billings/update/{id}", 100L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testBilling)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/billings/delete/{id} → deletes billing")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(100L);

        mockMvc.perform(delete("/api/billings/delete/{id}", 100L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(100L);
    }
}
