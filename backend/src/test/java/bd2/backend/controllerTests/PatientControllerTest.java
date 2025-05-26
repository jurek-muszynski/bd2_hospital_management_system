package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.doctor.Doctor;
import bd2.backend.location.Location;
import bd2.backend.medicalHistory.MedicalHistory;
import bd2.backend.patient.Patient;
import bd2.backend.patient.PatientController;
import bd2.backend.patient.PatientService;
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

@WebMvcTest(PatientController.class)
@DisplayName("PatientController HTTP endpoints")
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService patientService;

    @Autowired
    private ObjectMapper objectMapper;

    private Patient testPatient;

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
        headDoctor.setRole("Doctor");
        headDoctor.setSpecialization("management");

        // Departament
        Department department = new Department("Oncology", "123456789", location, headDoctor);
        ReflectionTestUtils.setField(department, "id", 3L);

        // Lekarz
        Doctor doctor = new Doctor("John", "Doe", LocalDate.of(1980, 1, 1), "M",
                "john.doe@example.com", "123456789", "Street 1", "Doctor", "oncologist", department);
        ReflectionTestUtils.setField(doctor, "id", 1L);

        // Pacjent
        Patient patient = new Patient();
        ReflectionTestUtils.setField(patient, "id", 1L);
        patient.setFirstName("John");
        patient.setLastName("Doe");
        patient.setDateOfBirth(LocalDate.of(1990, 3, 10));
        patient.setGender("M");
        patient.setEmail("john.doe@example.com");
        patient.setMobile("+48111222333");
        patient.setAddress("456 Side St");
        patient.setRole("Patient");

        // Historia medyczna
        MedicalHistory history = new MedicalHistory(LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31), doctor, null);
        ReflectionTestUtils.setField(history, "id", 1001L);
        patient.setMedicalHistory(null);

        testPatient = patient;
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/patients/all → return all patients")
    void getAllPatients_ShouldReturnAll() throws Exception {
        when(patientService.getAllPatients()).thenReturn(Arrays.asList(testPatient, new Patient()));

        mockMvc.perform(get("/api/patients/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/patients/get/{id} → return patient by id")
    void getPatientById_ShouldReturnPatient() throws Exception {
        when(patientService.getPatientById(1L)).thenReturn(Optional.of(testPatient));

        mockMvc.perform(get("/api/patients/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/patients/add → create new patient")
    void createPatient_ShouldReturnCreatedPatient() throws Exception {
        when(patientService.createPatient(any(Patient.class))).thenReturn(testPatient);

        System.out.println("ObiektPacy:" + objectMapper.writeValueAsString(testPatient));

        mockMvc.perform(post("/api/patients/add")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testPatient)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andDo(result  -> {
                    System.out.println("RESPONSE: " + result.getResponse().getContentAsString());
                    System.out.println("STATUS: " + result.getResponse().getStatus());
                    });
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/patients/update/{id} → update patient")
    void updatePatient_ShouldReturnUpdatedPatient() throws Exception {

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
        headDoctor.setRole("Doctor");
        headDoctor.setSpecialization("management");

        // Departament
        Department department = new Department("Oncology", "123456789", location, headDoctor);
        ReflectionTestUtils.setField(department, "id", 3L);

        // Lekarz
        Doctor doctor = new Doctor("John", "Doe", LocalDate.of(1980, 1, 1), "M",
                "john.doe@example.com", "123456789", "Street 1", "Doctor", "oncologist", department);
        ReflectionTestUtils.setField(doctor, "id", 1L);

        // Pacjent
        Patient updated = new Patient();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setFirstName("John");
        updated.setLastName("Smith");
        updated.setDateOfBirth(LocalDate.of(1990, 3, 10));
        updated.setGender("M");
        updated.setEmail("john.smith@example.com");
        updated.setMobile("+48111222333");
        updated.setAddress("456 Side St");
        updated.setRole("Patient");

        // Historia medyczna
        MedicalHistory history = new MedicalHistory(LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31), doctor, null);
        ReflectionTestUtils.setField(history, "id", 1001L);
        updated.setMedicalHistory(null);


        ReflectionTestUtils.setField(updated, "id", 1L);
        when(patientService.updatePatient(eq(1L), any(Patient.class))).thenReturn(updated);

        mockMvc.perform(put("/api/patients/update/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.email").value("john.smith@example.com"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/patients/delete/{id} → delete patient")
    void deletePatient_ShouldReturnNoContent() throws Exception {
        doNothing().when(patientService).deletePatient(1L);

        mockMvc.perform(delete("/api/patients/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(patientService).deletePatient(1L);
    }
}
