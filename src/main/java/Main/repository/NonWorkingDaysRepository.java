package Main.repository;

import Main.entity.NonWorkingDays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface NonWorkingDaysRepository extends JpaRepository<NonWorkingDays, Long> {
    List<NonWorkingDays> findByEmployeeId(Integer employeeId);

    @Query("SELECT COUNT(n) > 0 FROM NonWorkingDays n WHERE n.employeeId = :employeeId " +
            "AND n.startDate <= :dateWork AND (n.endDate IS NULL OR n.endDate >= :dateWork)")
    boolean isEmployeeInNonWorkingDay(@Param("employeeId") Integer employeeId, @Param("dateWork") LocalDate dateWork);
}