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
                    if (authority.getFirstName() != null) {
                        existing.setFirstName(authority.getFirstName());
                    }
                    if (authority.getLastName() != null) {
                        existing.setLastName(authority.getLastName());
                    }
                    if (authority.getDateOfBirth() != null) {
                        existing.setDateOfBirth(authority.getDateOfBirth());
                    }
                    if (authority.getGender() != null) {
                        existing.setGender(authority.getGender());
                    }
                    if (authority.getEmail() != null) {
                        existing.setEmail(authority.getEmail());
                    }
                    if (authority.getMobile() != null) {
                        existing.setMobile(authority.getMobile());
                    }
                    if (authority.getAddress() != null) {
                        existing.setAddress(authority.getAddress());
                    }
                    if (authority.getRole() != null) {
                        existing.setRole(authority.getRole());
                    }

                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Authority not found with id: " + id));
    }


    public void deleteAuthority(Long id) {
        repository.deleteById(id);
    }
}
