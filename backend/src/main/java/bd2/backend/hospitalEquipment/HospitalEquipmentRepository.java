// src/main/java/bd2/backend/hospitalequipment/HospitalEquipmentRepository.java
package bd2.backend.hospitalEquipment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalEquipmentRepository extends JpaRepository<HospitalEquipment, Long> {
}
