package bd2.backend.controllerTests;

import bd2.backend.authority.Authority;
import bd2.backend.medicalAuthority.MedicalAuthority;
import bd2.backend.medicalAuthority.MedicalAuthorityController;
import bd2.backend.medicalAuthority.MedicalAuthorityService;
import bd2.backend.patient.Patient;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MedicalAuthorityController.class)
@DisplayName("MedicalAuthorityController HTTP endpoints")
public class MedicalAuthorityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MedicalAuthorityService service;

    @Autowired
    private ObjectMapper objectMapper;

    private MedicalAuthority testLink;

    @BeforeEach
    void setUp() {
        Patient patient = new Patient(
                "Alice", "Smith",
                LocalDate.of(1985, 1, 15), "F",
                "alice@example.com", "+48123456789", "Main St 1", "Patient", 2002L
        );
        ReflectionTestUtils.setField(patient, "id", 1L);

        Authority authority = new Authority(
                "Mark", "Johnson",
                LocalDate.of(1970, 6, 5), "M",
                "mark.johnson@gov.org", "+48987654321", "Gov St 10", "Authority"
        );
        ReflectionTestUtils.setField(authority, "id", 10L);

        testLink = new MedicalAuthority(patient, authority);
        ReflectionTestUtils.setField(testLink, "id", 100L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medicalAuthorities/all → return all links")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testLink, new MedicalAuthority()));

        mockMvc.perform(get("/api/medicalAuthorities/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/medicalAuthorities/get/{id} → return specific link")
    void getById_ShouldReturnLink() throws Exception {
        when(service.getById(100L)).thenReturn(Optional.of(testLink));

        mockMvc.perform(get("/api/medicalAuthorities/get/{id}", 100L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.patient.id").value(1))
                .andExpect(jsonPath("$.authority.id").value(10));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/medicalAuthorities/add → create new link")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(MedicalAuthority.class))).thenReturn(testLink);

        mockMvc.perform(post("/api/medicalAuthorities/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testLink)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.patient.id").value(1))
                .andExpect(jsonPath("$.authority.id").value(10));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/medicalAuthorities/update/{id} → update link")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(100L), any(MedicalAuthority.class))).thenReturn(testLink);

        mockMvc.perform(put("/api/medicalAuthorities/update/{id}", 100L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testLink)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/medicalAuthorities/delete/{id} → delete link")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(100L);

        mockMvc.perform(delete("/api/medicalAuthorities/delete/{id}", 100L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(100L);
    }
}
