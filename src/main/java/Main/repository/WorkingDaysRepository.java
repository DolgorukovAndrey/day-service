package Main.repository;

import Main.entity.WorkingDays;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkingDaysRepository extends JpaRepository<WorkingDays, Long> {
    List<WorkingDays> findByEmployeeId(Integer employeeId);
}