package bd2.backend.location;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    private final LocationRepository repo;

    @Autowired
    public LocationService(LocationRepository repo) {
        this.repo = repo;
    }

    public List<Location> getAllLocations() {
        return repo.findAll();
    }

    public Optional<Location> getLocationById(Long id) {
        return repo.findById(id);
    }

    public Location createLocation(Location location) {
        return repo.save(location);
    }

    public Location updateLocation(Long id, Location details) {
        Location loc = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found"));
        if (loc.getName() != null) loc.setName(details.getName());
        return repo.save(loc);
    }

    public void deleteLocation(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found");
        }
        repo.deleteById(id);
    }
}
