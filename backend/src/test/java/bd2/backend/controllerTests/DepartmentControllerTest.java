package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentController;
import bd2.backend.department.DepartmentRequestDTO;
import bd2.backend.department.DepartmentResponseDTO;
import bd2.backend.department.DepartmentService;
import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorService;
import bd2.backend.location.Location;
import bd2.backend.location.LocationService;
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

import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DepartmentController.class)
@DisplayName("DepartmentController HTTP endpoints")
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DepartmentService departmentService;

    @MockBean
    private LocationService locationService;

    @MockBean
    private DoctorService doctorService;

    @Autowired
    private ObjectMapper objectMapper;

    private Department testDepartment;
    private Doctor testDoctor;
    private Location testLocation;

    @BeforeEach
    void setUp() {
        // przygotowanie doktora
        testDoctor = new Doctor();
        ReflectionTestUtils.setField(testDoctor, "id", 10L);
        testDoctor.setFirstName("House");
        testDoctor.setLastName("Gregory");

        // przygotowanie lokalizacji
        testLocation = new Location();
        ReflectionTestUtils.setField(testLocation, "id", 2L);
        testLocation.setName("Main Hospital");

        // przygotowanie departamentu
        testDepartment = new Department();
        ReflectionTestUtils.setField(testDepartment, "id", 1L);
        testDepartment.setName("Cardiology");
        testDepartment.setPhoneNumber("123-456");
        testDepartment.setLocation(testLocation);
        testDepartment.setHeadDoctor(testDoctor);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/departments/all → return all departments")
    void getAllDepartments_ShouldReturnAll() throws Exception {
        Department another = new Department();
        ReflectionTestUtils.setField(another, "id", 2L);
        another.setName("Neurology");
        another.setPhoneNumber("654-321");
        Location loc2 = new Location();
        ReflectionTestUtils.setField(loc2, "id", 3L);
        loc2.setName("East Hospital");
        another.setLocation(loc2);
        another.setHeadDoctor(testDoctor);

        when(departmentService.getAllDepartments())
                .thenReturn(Arrays.asList(testDepartment, another));

        mockMvc.perform(get("/api/departments/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/departments/get/{id} → return department by id")
    void getDepartmentById_ShouldReturnDepartment() throws Exception {
        when(departmentService.getDepartmentById(1L))
                .thenReturn(Optional.of(testDepartment));

        mockMvc.perform(get("/api/departments/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Cardiology"))
                .andExpect(jsonPath("$.location.id").value(2))
                .andExpect(jsonPath("$.location.name").value("Main Hospital"))
                // headDoctor w DepartmentResponseDTO to Long (ID), a nie obiekt
                .andExpect(jsonPath("$.headDoctorId").value(10));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/departments/add → create new department")
    void createDepartment_ShouldReturnCreatedDepartment() throws Exception {
        DepartmentRequestDTO dto = new DepartmentRequestDTO(
                1L,
                "Cardiology",
                "123-456",
                2L, // locationId
                10L // headDoctorId
        );

        when(locationService.getLocationById(2L)).thenReturn(Optional.of(testLocation));
        when(doctorService.getDoctorById(10L)).thenReturn(Optional.of(testDoctor));
        when(departmentService.createDepartment(any(Department.class)))
                .thenReturn(testDepartment);

        mockMvc.perform(post("/api/departments/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Cardiology"))
                .andExpect(jsonPath("$.phoneNumber").value("123-456"))
                .andExpect(jsonPath("$.location.id").value(2))
                .andExpect(jsonPath("$.location.name").value("Main Hospital"))
                .andExpect(jsonPath("$.headDoctorId").value(10));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/departments/update/{id} → update department")
    void updateDepartment_ShouldReturnUpdatedDepartment() throws Exception {
        Location updatedLocation = new Location();
        ReflectionTestUtils.setField(updatedLocation, "id", 4L);
        updatedLocation.setName("East Wing");

        Department updated = new Department();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setName("Oncology");
        updated.setPhoneNumber("999-888");
        updated.setLocation(updatedLocation);
        updated.setHeadDoctor(testDoctor);

        when(departmentService.updateDepartment(eq(1L), any(Department.class)))
                .thenReturn(updated);

        mockMvc.perform(put("/api/departments/update/{id}", 1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Oncology"))
                .andExpect(jsonPath("$.location.id").value(4))
                .andExpect(jsonPath("$.location.name").value("East Wing"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/departments/delete/{id} → delete department")
    void deleteDepartment_ShouldReturnNoContent() throws Exception {
        doNothing().when(departmentService).deleteDepartment(1L);

        mockMvc.perform(delete("/api/departments/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(departmentService).deleteDepartment(1L);
    }
}
