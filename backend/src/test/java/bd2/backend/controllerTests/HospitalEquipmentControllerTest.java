// src/test/java/bd2/backend/controllerTests/HospitalEquipmentControllerTest.java
package bd2.backend.controllerTests;

import bd2.backend.hospitalEquipment.HospitalEquipment;
import bd2.backend.hospitalEquipment.HospitalEquipmentController;
import bd2.backend.hospitalEquipment.HospitalEquipmentResponseDTO;
import bd2.backend.hospitalEquipment.HospitalEquipmentService;
import bd2.backend.hospitalRoom.HospitalRoom;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class HospitalEquipmentControllerTest {

    @Mock
    private HospitalEquipmentService service;

    @InjectMocks
    private HospitalEquipmentController controller;

    private HospitalEquipment equipment;
    private HospitalRoom room;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        room = new HospitalRoom();
        ReflectionTestUtils.setField(room, "id", 1L);
        room.setType("Operating Room");
        room.setFloor(1);

        equipment = new HospitalEquipment();
        ReflectionTestUtils.setField(equipment, "id", 1L);
        equipment.setName("X-Ray Machine");
        equipment.setType("Diagnostic");
        equipment.setIsUsed("Y");
        equipment.setDescription("Digital X-Ray Machine");
        equipment.setLastMaintenanceDate(LocalDate.now());
        equipment.setHospitalRoom(room);
    }

    @Test
    void getAll_ShouldReturnListOfEquipment() {
        when(service.getAll()).thenReturn(Arrays.asList(equipment));

        ResponseEntity<List<HospitalEquipmentResponseDTO>> response = controller.getAll();
        List<HospitalEquipmentResponseDTO> result = response.getBody();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(equipment.getId(), result.get(0).getId());
        assertEquals(equipment.getName(), result.get(0).getName());
        assertEquals(equipment.getType(), result.get(0).getType());
        assertEquals(equipment.getIsUsed(), result.get(0).getIsUsed());
        assertEquals(equipment.getDescription(), result.get(0).getDescription());
        assertEquals(equipment.getLastMaintenanceDate(), result.get(0).getLastMaintenanceDate());
        assertEquals(room.getId(), result.get(0).getHospitalRoom().getId());
    }

    @Test
    void getById_WhenExists_ShouldReturnEquipment() {
        when(service.getById(1L)).thenReturn(Optional.of(equipment));

        ResponseEntity<HospitalEquipmentResponseDTO> response = controller.getById(1L);

        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals(equipment.getId(), response.getBody().getId());
        assertEquals(equipment.getName(), response.getBody().getName());
        assertEquals(room.getId(), response.getBody().getHospitalRoom().getId());
    }

    @Test
    void getById_WhenNotExists_ShouldReturnNotFound() {
        when(service.getById(1L)).thenReturn(Optional.empty());

        ResponseEntity<HospitalEquipmentResponseDTO> response = controller.getById(1L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void create_ShouldReturnCreatedEquipment() {
        when(service.create(any(HospitalEquipment.class))).thenReturn(equipment);

        ResponseEntity<HospitalEquipmentResponseDTO> response = controller.create(equipment);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(equipment.getId(), response.getBody().getId());
        assertEquals(equipment.getName(), response.getBody().getName());
        assertEquals(room.getId(), response.getBody().getHospitalRoom().getId());
    }

    @Test
    void update_WhenExists_ShouldReturnUpdatedEquipment() {
        when(service.update(eq(1L), any(HospitalEquipment.class))).thenReturn(equipment);

        ResponseEntity<HospitalEquipmentResponseDTO> response = controller.update(1L, equipment);

        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals(equipment.getId(), response.getBody().getId());
        assertEquals(equipment.getName(), response.getBody().getName());
        assertEquals(room.getId(), response.getBody().getHospitalRoom().getId());
    }

    @Test
    void delete_ShouldReturnOk() {
        doNothing().when(service).delete(1L);

        ResponseEntity<Void> response = controller.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(service, times(1)).delete(1L);
    }
}
