package Main.repository;

import Main.entity.WorkingDays;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface WorkingDaysRepository extends JpaRepository<WorkingDays, Long> {
    List<WorkingDays> findByEmployeeId(Integer employeeId);
    List<WorkingDays> findByEmployeeIdAndDateBetween(Integer employeeId, LocalDate start, LocalDate end);
    boolean existsByEmployeeIdAndDateWork(Integer employeeId, LocalDate dateWork);
}