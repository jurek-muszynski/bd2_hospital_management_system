// src/test/java/bd2/backend/controllerTests/HospitalRoomControllerTest.java
package bd2.backend.controllerTests;

import bd2.backend.department.Department;
import bd2.backend.department.DepartmentService;
import bd2.backend.hospitalRoom.*;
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

@WebMvcTest(HospitalRoomController.class)
@DisplayName("HospitalRoomController HTTP endpoints")
class HospitalRoomControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockBean private HospitalRoomService service;
    @MockBean private DepartmentService departmentService;
    @Autowired private ObjectMapper objectMapper;

    private HospitalRoom testRoom;
    private Department testDepartment;
    private HospitalRoomRequestDTO testRequestDTO;
    private HospitalRoomResponseDTO testResponseDTO;

    @BeforeEach
    void setUp() {
        // Set up test department
        testDepartment = new Department();
        ReflectionTestUtils.setField(testDepartment, "id", 1L);
        testDepartment.setName("Cardiology");

        // Set up test room
        testRoom = new HospitalRoom();
        ReflectionTestUtils.setField(testRoom, "id", 1L);
        testRoom.setType("ICU");
        testRoom.setCapacity(2);
        testRoom.setFloor(3);
        testRoom.setDepartment(testDepartment);

        // Set up test DTOs
        testRequestDTO = new HospitalRoomRequestDTO(
                "ICU",
                2,
                3,
                1L
        );

        testResponseDTO = new HospitalRoomResponseDTO(
                1L,
                "ICU",
                2,
                3,
                new HospitalRoomResponseDTO.DepartmentShortInfo(1L, "Cardiology")
        );
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("GET /api/hospitalRooms/all → return all rooms")
    void getAll_ShouldReturnAll() throws Exception {
        HospitalRoom other = new HospitalRoom();
        ReflectionTestUtils.setField(other, "id", 2L);
        other.setType("Standard");
        other.setCapacity(4);
        other.setFloor(2);
        other.setDepartment(testDepartment);

        when(service.getAll()).thenReturn(Arrays.asList(testRoom, other));

        mockMvc.perform(get("/api/hospitalRooms/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].type").value("ICU"))
                .andExpect(jsonPath("$[0].capacity").value(2))
                .andExpect(jsonPath("$[0].floor").value(3))
                .andExpect(jsonPath("$[0].department.id").value(1))
                .andExpect(jsonPath("$[0].department.name").value("Cardiology"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("GET /api/hospitalRooms/get/{id} → return room by id")
    void getById_ShouldReturnRoom() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testRoom));

        mockMvc.perform(get("/api/hospitalRooms/get/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.type").value("ICU"))
                .andExpect(jsonPath("$.capacity").value(2))
                .andExpect(jsonPath("$.floor").value(3))
                .andExpect(jsonPath("$.department.id").value(1))
                .andExpect(jsonPath("$.department.name").value("Cardiology"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("POST /api/hospitalRooms/add → create room")
    void create_ShouldReturnCreated() throws Exception {
        when(departmentService.getDepartmentById(1L)).thenReturn(Optional.of(testDepartment));
        when(service.create(any(HospitalRoom.class))).thenReturn(testRoom);

        mockMvc.perform(post("/api/hospitalRooms/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.type").value("ICU"))
                .andExpect(jsonPath("$.capacity").value(2))
                .andExpect(jsonPath("$.floor").value(3))
                .andExpect(jsonPath("$.department.id").value(1))
                .andExpect(jsonPath("$.department.name").value("Cardiology"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("PUT /api/hospitalRooms/update/{id} → update room")
    void update_ShouldReturnUpdated() throws Exception {
        HospitalRoomRequestDTO updateDTO = new HospitalRoomRequestDTO(
                "Standard",
                4,
                2,
                1L
        );

        HospitalRoom updated = new HospitalRoom();
        ReflectionTestUtils.setField(updated, "id", 1L);
        updated.setType("Standard");
        updated.setCapacity(4);
        updated.setFloor(2);
        updated.setDepartment(testDepartment);

        when(service.getById(1L)).thenReturn(Optional.of(testRoom));
        when(departmentService.getDepartmentById(1L)).thenReturn(Optional.of(testDepartment));
        when(service.update(eq(1L), any(HospitalRoom.class))).thenReturn(updated);

        mockMvc.perform(put("/api/hospitalRooms/update/{id}", 1L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("Standard"))
                .andExpect(jsonPath("$.capacity").value(4))
                .andExpect(jsonPath("$.floor").value(2))
                .andExpect(jsonPath("$.department.id").value(1))
                .andExpect(jsonPath("$.department.name").value("Cardiology"));
    }

    @Test @WithMockUser(roles="ADMIN")
    @DisplayName("DELETE /api/hospitalRooms/delete/{id} → delete room")
    void delete_ShouldReturnNoContent() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(testRoom));
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/hospitalRooms/delete/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
