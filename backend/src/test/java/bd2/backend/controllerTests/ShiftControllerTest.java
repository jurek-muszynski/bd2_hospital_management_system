package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.doctor.Doctor;
import bd2.backend.location.Location;
import bd2.backend.shift.Shift;
import bd2.backend.shift.ShiftController;
import bd2.backend.shift.ShiftService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ShiftController.class)
@DisplayName("ShiftController HTTP endpoints")
public class ShiftControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ShiftService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Shift testShift;

    @BeforeEach
    void setUp() {
        Doctor doctor = new Doctor();
        ReflectionTestUtils.setField(doctor, "id", 1L);
        // ustaw inne wymagane pola doctor jeśli potrzebujesz

        Location location = new Location();
        ReflectionTestUtils.setField(location, "id", 10L);


        // Department
        Department department = new Department("Diagnostics", "123-456-789", location, doctor);
        ReflectionTestUtils.setField(department, "id", 20L);

        testShift = new Shift(
                LocalDate.of(2025, 5, 1),
                LocalDate.of(2025, 5, 2),
                department,
                doctor
        );
        ReflectionTestUtils.setField(testShift, "id", 100L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/shifts/all → return all shifts")
    void getAll_ShouldReturnAll() throws Exception {
        when(service.getAll()).thenReturn(Arrays.asList(testShift, new Shift()));

        mockMvc.perform(get("/api/shifts/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/shifts/get/{id} → return specific shift")
    void getById_ShouldReturnShift() throws Exception {
        when(service.getById(100L)).thenReturn(Optional.of(testShift));

        mockMvc.perform(get("/api/shifts/get/{id}", 100L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.department.id").value(20))
                .andExpect(jsonPath("$.doctor").value(1)); // tu zmiana z patient na doctor
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/shifts/add → create new shift")
    void create_ShouldReturnCreated() throws Exception {
        when(service.create(any(Shift.class))).thenReturn(testShift);

        mockMvc.perform(post("/api/shifts/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testShift)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.department.id").value(20))
                .andExpect(jsonPath("$.doctor").value(1)); // tu też
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/shifts/update/{id} → update shift")
    void update_ShouldReturnUpdated() throws Exception {
        when(service.update(eq(100L), any(Shift.class))).thenReturn(testShift);

        mockMvc.perform(put("/api/shifts/update/{id}", 100L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testShift)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(100));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/shifts/delete/{id} → delete shift")
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).delete(100L);

        mockMvc.perform(delete("/api/shifts/delete/{id}", 100L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(100L);
    }
}
