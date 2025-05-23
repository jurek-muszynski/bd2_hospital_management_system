package bd2.backend.controllerTests;

import bd2.backend.authority.Authority;
import bd2.backend.authority.AuthorityController;
import bd2.backend.authority.AuthorityService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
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

@ContextConfiguration(classes = bd2.backend.BackendApplication.class)
@WebMvcTest(AuthorityController.class)
@DisplayName("AuthorityController HTTP endpoints")
class AuthorityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthorityService authorityService;

    @Autowired
    private ObjectMapper objectMapper;

    private Authority testAuthority;

    @BeforeEach
    void setUp() {
        testAuthority = new Authority(
                "Anna",
                "Kowalska",
                LocalDate.of(1985, 7, 15),
                "F",
                "anna.kowalska@example.com",
                "+48123456789",
                "123 Main St",
                "Admin"
        );
        ReflectionTestUtils.setField(testAuthority, "id", 1L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/authorities → return all authorities")
    void getAllAuthorities_ShouldReturnAll() throws Exception {
        when(authorityService.getAllAuthorities()).thenReturn(Arrays.asList(testAuthority, new Authority()));

        mockMvc.perform(get("/api/authorities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/authorities/{id} → return authority by id")
    void getAuthorityById_ShouldReturnAuthority() throws Exception {
        when(authorityService.getAuthorityById(1L)).thenReturn(Optional.of(testAuthority));

        mockMvc.perform(get("/api/authorities/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Anna"))
                .andExpect(jsonPath("$.email").value("anna.kowalska@example.com"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/authorities → create new authority")
    void createAuthority_ShouldReturnCreatedAuthority() throws Exception {
        when(authorityService.createAuthority(any(Authority.class))).thenReturn(testAuthority);

        mockMvc.perform(post("/api/authorities")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testAuthority)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.lastName").value("Kowalska"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/authorities/{id} → update authority")
    void updateAuthority_ShouldReturnUpdatedAuthority() throws Exception {
        Authority updated = new Authority(
                "Anna",
                "Nowak",
                LocalDate.of(1985, 7, 15),
                "F",
                "anna.nowak@example.com",
                "+48123456789",
                "123 Main St",
                "Admin"
        );
        ReflectionTestUtils.setField(updated, "id", 1L);
        when(authorityService.updateAuthority(eq(1L), any(Authority.class))).thenReturn(updated);

        mockMvc.perform(put("/api/authorities/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Nowak"))
                .andExpect(jsonPath("$.email").value("anna.nowak@example.com"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/authorities/{id} → delete authority")
    void deleteAuthority_ShouldReturnNoContent() throws Exception {
        doNothing().when(authorityService).deleteAuthority(1L);

        mockMvc.perform(delete("/api/authorities/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(authorityService).deleteAuthority(1L);
    }
}
