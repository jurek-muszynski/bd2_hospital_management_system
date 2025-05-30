package bd2.backend.shift;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ShiftRepository extends JpaRepository<Shift, Long> {
    @Query("SELECT s FROM Shift s WHERE s.date = :date")
    List<Shift> findAllByDate(LocalDate date);

    @Query(value = "SELECT * FROM get_available_shifts_for_doctor(:doctorId)", nativeQuery = true)
    List<Object[]> getAvailableShiftsRaw(@Param("doctorId") Long doctorId);


}
