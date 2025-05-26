// src/main/java/bd2/backend/hospitalbed/HospitalBedRepository.java
package bd2.backend.hospitalBed;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalBedRepository extends JpaRepository<HospitalBed, Long> {
}
