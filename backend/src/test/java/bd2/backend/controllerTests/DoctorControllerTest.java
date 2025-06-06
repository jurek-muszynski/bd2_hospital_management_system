package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentService;
import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorController;
import bd2.backend.doctor.DoctorService;
import bd2.backend.doctor.DoctorWithShiftDTO;
import bd2.backend.shift.AvailableShiftDTO;
import bd2.backend.shift.Shift;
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
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DoctorController.class)
@DisplayName("DoctorController HTTP endpoints")
class DoctorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DoctorService doctorService;

    @MockBean
    private DepartmentService departmentService;

    @Autowired
    private ObjectMapper objectMapper;

    private Doctor testDoctor;
    private Shift testShift;
    private DoctorWithShiftDTO testDoctorWithShift;
    private Department testDepartment;

    @BeforeEach
    void setUp() {

        // przygotowanie Department
        testDepartment = new Department();
        ReflectionTestUtils.setField(testDepartment, "id", 5L);
        testDepartment.setName("Cardiology");
        testDepartment.setPhoneNumber("123-456");
        testDepartment.setLocation(null);     // pominięcie Location dla uproszczenia

        // przygotowanie Doctor
        testDoctor = new Doctor(
                "Alice",
                "Smith",
                LocalDate.of(1980, 5, 15),
                "F",
                "alice.smith@example.com",
                "+48123456789",
                "123 Main St",
                "Cardiology",
                testDepartment  // powiązanie z departamentem
        );
        ReflectionTestUtils.setField(testDoctor, "id", 1L);
        testShift = new Shift(
                LocalDate.now(),
                8.0f,
                null,
                testDoctor
        );
        ReflectionTestUtils.setField(testShift, "id", 1L);
        testDoctorWithShift = new DoctorWithShiftDTO(testDoctor, new AvailableShiftDTO(LocalDate.now(), 8.0f));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/doctors/all → return all doctors")
    void getAllDoctors_ShouldReturnAll() throws Exception {
        Doctor other = new Doctor();
        ReflectionTestUtils.setField(other, "id", 2L);
        other.setFirstName("Bob");
        other.setLastName("Brown");
        other.setSpecialization("Neurology");
        other.setDepartment(testDepartment);

        when(doctorService.getAllDoctors())
                .thenReturn(Arrays.asList(testDoctor, other));

        mockMvc.perform(get("/api/doctors/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Pierwszy lekarz (testDoctor)
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].firstName", is("Alice")))
                .andExpect(jsonPath("$[0].lastName", is("Smith")))
                .andExpect(jsonPath("$[0].specialization", is("Cardiology")))
                .andExpect(jsonPath("$[0].departmentInfo.id", is(5)))
                .andExpect(jsonPath("$[0].departmentInfo.name", is("Cardiology")))
                 // Drugi lekarz (other)
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].firstName", is("Bob")))
                .andExpect(jsonPath("$[1].lastName", is("Brown")))
                .andExpect(jsonPath("$[1].specialization", is("Neurology")))
                .andExpect(jsonPath("$[1].departmentInfo.id", is(5)))
                .andExpect(jsonPath("$[1].departmentInfo.name", is("Cardiology")));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/doctors/get/{id} → return doctor by id")
    void getDoctorById_ShouldReturnDoctor() throws Exception {
        when(doctorService.getDoctorById(1L)).thenReturn(Optional.of(testDoctor));

        mockMvc.perform(get("/api/doctors/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Alice")))
                .andExpect(jsonPath("$.lastName", is("Smith")))
                .andExpect(jsonPath("$.specialization", is("Cardiology")))
                .andExpect(jsonPath("$.departmentInfo.id", is(5)))
                .andExpect(jsonPath("$.departmentInfo.name", is("Cardiology")));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/doctors/add → create new doctor")
    void createDoctor_ShouldReturnCreatedDoctor() throws Exception {
        when(doctorService.createDoctor(any(Doctor.class))).thenReturn(testDoctor);

        mockMvc.perform(post("/api/doctors/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testDoctor)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Alice")))
                .andExpect(jsonPath("$.lastName", is("Smith")))
                .andExpect(jsonPath("$.specialization", is("Cardiology")))
                .andExpect(jsonPath("$.dateOfBirth", is("1980-05-15")))
                .andExpect(jsonPath("$.departmentInfo.id", is(5)))
                .andExpect(jsonPath("$.departmentInfo.name", is("Cardiology")));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/doctors/update/{id} → update doctor")
    void updateDoctor_ShouldReturnUpdatedDoctor() throws Exception {
        // Przygotuj zmienionego lekarza wraz z nową danymi, ale ten sam departament
        Doctor updatedDoc = new Doctor(
                "Alice",
                "Johnson",
                LocalDate.of(1980, 5, 15),
                "F",
                "alice.johnson@example.com",
                "+48123456789",
                "123 Main St",
                "Cardiology",
                testDepartment
        );
        ReflectionTestUtils.setField(updatedDoc, "id", 1L);

        when(doctorService.updateDoctor(eq(1L), any(Doctor.class))).thenReturn(updatedDoc);

        mockMvc.perform(put("/api/doctors/update/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedDoc)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Alice")))
                .andExpect(jsonPath("$.lastName", is("Johnson")))
                .andExpect(jsonPath("$.specialization", is("Cardiology")))
                .andExpect(jsonPath("$.departmentInfo.id", is(5)))
                .andExpect(jsonPath("$.departmentInfo.name", is("Cardiology")));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/doctors/delete/{id} → delete doctor")
    void deleteDoctor_ShouldReturnNoContent() throws Exception {
        doNothing().when(doctorService).deleteDoctor(1L);

        mockMvc.perform(delete("/api/doctors/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(doctorService).deleteDoctor(1L);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/doctors/available/today → return available doctors for today")
    void getAvailableDoctorsForToday_ShouldReturnAvailableDoctors() throws Exception {
        when(doctorService.getAvailableDoctorsForToday())
                .thenReturn(Arrays.asList(testDoctorWithShift));

        mockMvc.perform(get("/api/doctors/available/today"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].doctor.id").value(1))
                .andExpect(jsonPath("$[0].doctor.firstName").value("Alice"))
                .andExpect(jsonPath("$[0].shift.timeLeft").value(8.0));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/doctors/available → return available doctors for specific date")
    void getAvailableDoctorsForDate_ShouldReturnAvailableDoctors() throws Exception {
        LocalDate testDate = LocalDate.of(2024, 3, 20);
        when(doctorService.getAvailableDoctorsForDate(testDate))
                .thenReturn(Arrays.asList(testDoctorWithShift));

        mockMvc.perform(get("/api/doctors/available")
                        .param("date", testDate.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].doctor.id").value(1))
                .andExpect(jsonPath("$[0].doctor.firstName").value("Alice"))
                .andExpect(jsonPath("$[0].shift.timeLeft").value(8.0));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/doctors/{doctorId}/availability → set doctor availability")
    void setDoctorAvailability_ShouldReturnShift() throws Exception {
        LocalDate testDate = LocalDate.of(2024, 3, 20);
        when(doctorService.setDoctorAvailability(eq(1L), eq(testDate), eq(true)))
                .thenReturn(testShift);

        mockMvc.perform(post("/api/doctors/{doctorId}/availability", 1L)
                        .with(csrf())
                        .param("date", testDate.toString())
                        .param("isAvailable", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.timeLeft").value(8.0));
    }
}
