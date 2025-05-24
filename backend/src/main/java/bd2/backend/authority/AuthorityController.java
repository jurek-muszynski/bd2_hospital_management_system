package bd2.backend.authority;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authorities")
public class AuthorityController {

    private final AuthorityService service;

    @Autowired
    public AuthorityController(AuthorityService service) {
        this.service = service;
    }

    // GET /api/authorities
    @GetMapping("/all")
    public List<Authority> getAll() {
        return service.getAllAuthorities();
    }

    // GET /api/authorities/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Authority> getById(@PathVariable Long id) {
        return service.getAuthorityById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/authorities
    @PostMapping("/add")
    public ResponseEntity<Authority> create(@RequestBody Authority authority) {
        Authority created = service.createAuthority(authority);
        return ResponseEntity.status(201).body(created);
    }

    // PUT /api/authorities/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Authority> update(@PathVariable Long id, @RequestBody Authority authority) {
        Authority updated = service.updateAuthority(id, authority);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/authorities/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteAuthority(id);
        return ResponseEntity.noContent().build();
    }
}
