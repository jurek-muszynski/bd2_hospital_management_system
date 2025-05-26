package bd2.backend.controllerTests;

import bd2.backend.location.Location;
import bd2.backend.location.LocationController;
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

@WebMvcTest(LocationController.class)
@DisplayName("LocationController HTTP endpoints")
class LocationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LocationService locationService;

    @Autowired
    private ObjectMapper objectMapper;

    private Location testLocation;

    @BeforeEach
    void setUp() {
        testLocation = new Location();
        ReflectionTestUtils.setField(testLocation, "id", 2L);
        testLocation.setName("Main Hospital");
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/locations/all → return all locations")
    void getAllLocations_ShouldReturnAll() throws Exception {
        Location other = new Location();
        ReflectionTestUtils.setField(other, "id", 3L);
        other.setName("Downtown Clinic");

        when(locationService.getAllLocations())
                .thenReturn(Arrays.asList(testLocation, other));

        mockMvc.perform(get("/api/locations/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/locations/get/{id} → return location by id")
    void getLocationById_ShouldReturnLocation() throws Exception {
        when(locationService.getLocationById(2L))
                .thenReturn(Optional.of(testLocation));

        mockMvc.perform(get("/api/locations/get/{id}", 2L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Main Hospital"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/locations/add → create new location")
    void createLocation_ShouldReturnCreated() throws Exception {
        when(locationService.createLocation(any(Location.class)))
                .thenReturn(testLocation);

        mockMvc.perform(post("/api/locations/add")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(testLocation)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Main Hospital"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("PUT /api/locations/update/{id} → update location")
    void updateLocation_ShouldReturnUpdated() throws Exception {
        Location updated = new Location();
        ReflectionTestUtils.setField(updated, "id", 2L);
        updated.setName("Uptown Branch");

        when(locationService.updateLocation(eq(2L), any(Location.class)))
                .thenReturn(updated);

        mockMvc.perform(put("/api/locations/update/{id}", 2L)
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Uptown Branch"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("DELETE /api/locations/delete/{id} → delete location")
    void deleteLocation_ShouldReturnNoContent() throws Exception {
        doNothing().when(locationService).deleteLocation(2L);

        mockMvc.perform(delete("/api/locations/delete/{id}", 2L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(locationService).deleteLocation(2L);
    }
}
