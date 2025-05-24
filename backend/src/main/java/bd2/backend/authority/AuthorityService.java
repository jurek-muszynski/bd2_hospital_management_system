package bd2.backend.authority;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorityService {

    private final AuthorityRepository repository;

    @Autowired
    public AuthorityService(AuthorityRepository repository) {
        this.repository = repository;
    }

    public List<Authority> getAllAuthorities() {
        return repository.findAll();
    }

    public Optional<Authority> getAuthorityById(Long id) {
        return repository.findById(id);
    }

    public Authority createAuthority(Authority authority) {
        return repository.save(authority);
    }

    public Authority updateAuthority(Long id, Authority authority) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(authority.getFirstName());
                    existing.setLastName(authority.getLastName());
                    existing.setDateOfBirth(authority.getDateOfBirth());
                    existing.setGender(authority.getGender());
                    existing.setEmail(authority.getEmail());
                    existing.setMobile(authority.getMobile());
                    existing.setAddress(authority.getAddress());
                    existing.setRole(authority.getRole());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Authority not found with id: " + id));
    }

    public void deleteAuthority(Long id) {
        repository.deleteById(id);
    }
}
