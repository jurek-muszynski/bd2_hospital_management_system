// src/main/java/bd2/backend/hospitalroom/HospitalRoomRepository.java
package bd2.backend.hospitalRoom;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalRoomRepository extends JpaRepository<HospitalRoom, Long> {
}
