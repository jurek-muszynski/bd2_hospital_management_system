package bd2.backend.location;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    private final LocationService service;

    @Autowired
    public LocationController(LocationService service) {
        this.service = service;
    }

    // GET /api/locations/all
    @GetMapping("/all")
    public List<Location> getAll() {
        return service.getAllLocations();
    }

    // GET /api/locations/get/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Location> getById(@PathVariable Long id) {
        return service.getLocationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/locations/add
    @PostMapping("/add")
    public ResponseEntity<Location> create(@RequestBody Location location) {
        Location created = service.createLocation(location);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/locations/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Location> update(@PathVariable Long id, @RequestBody Location location) {
        Location updated = service.updateLocation(id, location);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/locations/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }
}
