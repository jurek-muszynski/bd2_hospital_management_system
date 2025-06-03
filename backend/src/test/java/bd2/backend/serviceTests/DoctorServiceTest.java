package bd2.backend.serviceTests;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentRepository;
import bd2.backend.doctor.Doctor;
import bd2.backend.doctor.DoctorRepository;
import bd2.backend.doctor.DoctorService;
import bd2.backend.doctor.DoctorWithShiftDTO;
import bd2.backend.shift.AvailableShiftDTO;
import bd2.backend.shift.Shift;
import bd2.backend.shift.ShiftRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
@DisplayName("DoctorService business logic")
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ShiftRepository shiftRepository;

    private DoctorService doctorService;

    private Doctor testDoctor;
    private Shift testShift;
    private Department testDepartment;

    @BeforeEach
    void setUp() {
        doctorService = new DoctorService(doctorRepository, departmentRepository, shiftRepository);

        testDepartment = new Department("Cardiology", "123-456-789", null, null);
        ReflectionTestUtils.setField(testDepartment, "id", 1L);

        testDoctor = new Doctor(
                "Jan",
                "Pawel",
                LocalDate.of(2000, 1, 1),
                "M",
                "jan.pawel@example.com",
                "+48123456789",
                "Warszawska 1",
                "Doctor",
                "Cardiology",
                testDepartment
        );
        ReflectionTestUtils.setField(testDoctor, "id", 1L);

        testShift = new Shift(
                LocalDate.now(),
                8.0f,
                testDepartment,
                testDoctor
        );
        ReflectionTestUtils.setField(testShift, "id", 1L);
    }

    @Test
    @DisplayName("getAvailableDoctorsForToday should return doctors with available shifts")
    void getAvailableDoctorsForToday_ShouldReturnAvailableDoctors() {
        when(shiftRepository.findAllByDate(any(LocalDate.class)))
                .thenReturn(Arrays.asList(testShift));

        List<DoctorWithShiftDTO> availableDoctors = doctorService.getAvailableDoctorsForToday();

        assertNotNull(availableDoctors);
        assertEquals(1, availableDoctors.size());
        assertEquals(testDoctor, availableDoctors.get(0).getDoctor());
        assertEquals(8.0f, availableDoctors.get(0).getShift().getTimeLeft());
    }

    @Test
    @DisplayName("getAvailableDoctorsForDate should return doctors with available shifts")
    void getAvailableDoctorsForDate_ShouldReturnAvailableDoctors() {
        LocalDate testDate = LocalDate.of(2024, 3, 20);
        when(shiftRepository.findAllByDate(testDate))
                .thenReturn(Arrays.asList(testShift));

        List<DoctorWithShiftDTO> availableDoctors = doctorService.getAvailableDoctorsForDate(testDate);

        assertNotNull(availableDoctors);
        assertEquals(1, availableDoctors.size());
        assertEquals(testDoctor, availableDoctors.get(0).getDoctor());
        assertEquals(8.0f, availableDoctors.get(0).getShift().getTimeLeft());
    }

    @Test
    @DisplayName("setDoctorAvailability should create new shift when none exists")
    void setDoctorAvailability_ShouldCreateNewShift() {
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(testDoctor));
        when(shiftRepository.findAllByDate(any(LocalDate.class))).thenReturn(Arrays.asList());
        when(shiftRepository.save(any(Shift.class))).thenReturn(testShift);

        Shift result = doctorService.setDoctorAvailability(1L, LocalDate.now(), true);

        assertNotNull(result);
        assertEquals(8.0f, result.getTimeLeft());
        verify(shiftRepository).save(any(Shift.class));
    }

    @Test
    @DisplayName("setDoctorAvailability should update existing shift")
    void setDoctorAvailability_ShouldUpdateExistingShift() {
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(testDoctor));
        when(shiftRepository.findAllByDate(any(LocalDate.class))).thenReturn(Arrays.asList(testShift));
        when(shiftRepository.save(any(Shift.class))).thenReturn(testShift);

        Shift result = doctorService.setDoctorAvailability(1L, LocalDate.now(), true);

        assertNotNull(result);
        assertEquals(8.0f, result.getTimeLeft());
        verify(shiftRepository).save(any(Shift.class));
    }

    @Test
    @DisplayName("setDoctorAvailability should throw exception when doctor not found")
    void setDoctorAvailability_ShouldThrowException_WhenDoctorNotFound() {
        when(doctorRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () ->
                doctorService.setDoctorAvailability(1L, LocalDate.now(), true));
    }

    @Test
    @DisplayName("getAvailableDoctorsForDate should return only available doctors from multiple doctors across departments")
    void getAvailableDoctorsForDate_ShouldReturnOnlyAvailableDoctors() {
        // Create departments
        Department cardiologyDept = new Department("Cardiology", "123-456-789", null, null);
        Department orthopeadicsDept = new Department("Orthopeadics", "111-222-333", null, null);
        Department dentalDept = new Department("Stomatology", "444-555-666", null, null);

        ReflectionTestUtils.setField(cardiologyDept, "id", 1L);
        ReflectionTestUtils.setField(orthopeadicsDept, "id", 11L);
        ReflectionTestUtils.setField(dentalDept, "id", 4L);

        // Create 5 doctors in different departments
        Doctor doctor1 = new Doctor("Jan", "Kowalski", LocalDate.of(1980, 1, 1), "M", "jan@example.com", "123", "Address 1", "Doctor", "Cardiology", cardiologyDept);
        Doctor doctor2 = new Doctor("Anna", "Nowak", LocalDate.of(1985, 2, 2), "F", "anna@example.com", "456", "Address 2", "Doctor", "Cardiology", cardiologyDept);
        Doctor doctor3 = new Doctor("Piotr", "Wiśniewski", LocalDate.of(1990, 3, 3), "M", "piotr@example.com", "789", "Address 3", "Doctor", "Orthopeadics", orthopeadicsDept);
        Doctor doctor4 = new Doctor("Maria", "Lewandowska", LocalDate.of(1988, 4, 4), "F", "maria@example.com", "012", "Address 4", "Doctor", "Stomatology", dentalDept);
        Doctor doctor5 = new Doctor("Tomasz", "Zieliński", LocalDate.of(1992, 5, 5), "M", "tomasz@example.com", "345", "Address 5", "Doctor", "Cardiology", cardiologyDept);

        // Set IDs for all doctors
        ReflectionTestUtils.setField(doctor1, "id", 1L);
        ReflectionTestUtils.setField(doctor2, "id", 2L);
        ReflectionTestUtils.setField(doctor3, "id", 3L);
        ReflectionTestUtils.setField(doctor4, "id", 4L);
        ReflectionTestUtils.setField(doctor5, "id", 5L);

        // Create shifts for 3 available doctors (including one from Orthopeadics)
        Shift shift1 = new Shift(LocalDate.now(), 8.0f, cardiologyDept, doctor1);
        Shift shift2 = new Shift(LocalDate.now(), 8.0f, cardiologyDept, doctor2);
        Shift shift3 = new Shift(LocalDate.now(), 8.0f, orthopeadicsDept, doctor3);

        // Mock the repository to return only the shifts for available doctors
        when(shiftRepository.findAllByDate(any(LocalDate.class)))
                .thenReturn(Arrays.asList(shift1, shift2, shift3));

        // Get available doctors
        List<DoctorWithShiftDTO> availableDoctors = doctorService.getAvailableDoctorsForToday();

        // Verify results
        assertNotNull(availableDoctors);
        assertEquals(3, availableDoctors.size());

        // Verify each doctor and their shift information
        assertTrue(availableDoctors.stream()
                .anyMatch(dto -> dto.getDoctor().equals(doctor1) &&
                        dto.getShift().getTimeLeft() == 8.0f));
        assertTrue(availableDoctors.stream()
                .anyMatch(dto -> dto.getDoctor().equals(doctor2) &&
                        dto.getShift().getTimeLeft() == 8.0f));
        assertTrue(availableDoctors.stream()
                .anyMatch(dto -> dto.getDoctor().equals(doctor3) &&
                        dto.getShift().getTimeLeft() == 8.0f));

        // Verify doctors without shifts are not included
        assertFalse(availableDoctors.stream()
                .anyMatch(dto -> dto.getDoctor().equals(doctor4)));
        assertFalse(availableDoctors.stream()
                .anyMatch(dto -> dto.getDoctor().equals(doctor5)));

        // Verify repository was called with correct date
        verify(shiftRepository).findAllByDate(LocalDate.now());
    }
}
