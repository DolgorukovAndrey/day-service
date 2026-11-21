package Main.repository;

import Main.entity.NonWorkingDays;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NonWorkingDaysRepository extends JpaRepository<NonWorkingDays, Long> {
    List<NonWorkingDays> findByEmployeeId(Integer employeeId);
}