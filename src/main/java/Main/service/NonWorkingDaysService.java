package Main.service;

import Main.entity.NonWorkingDays;
import Main.entity.WorkingDays;
import Main.repository.NonWorkingDaysRepository;
import Main.repository.WorkingDaysRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;


@Service
@Transactional
public class NonWorkingDaysService {
    private final NonWorkingDaysRepository nonWorkingDaysRepository;
    private final WorkingDaysRepository workingDaysRepository;

    @Autowired
    public NonWorkingDaysService(NonWorkingDaysRepository nonWorkingDaysRepository,
                                 WorkingDaysRepository workingDaysRepository) {
        this.nonWorkingDaysRepository = nonWorkingDaysRepository;
        this.workingDaysRepository = workingDaysRepository;
    }

    public void create(NonWorkingDays nonWorkingDays) {
        LocalDate start = nonWorkingDays.getStartDate();
        LocalDate end = nonWorkingDays.getEndDate();
        if (end == null){
            end = LocalDate.now();
        }
        List<NonWorkingDays> existingDays = nonWorkingDaysRepository.findByEmployeeId(nonWorkingDays.getEmployeeId());
        for (NonWorkingDays existing: existingDays) {
            LocalDate existingEnd = existing.getEndDate();
            if (existingEnd == null){
                existingEnd = LocalDate.now();
            }

            if (!start.isAfter(existingEnd) && !end.isBefore(existing.getStartDate())) {
                throw new RuntimeException("Период пересекается с уже существующим нерабочим днем (отпуском/больничным)");
            }
        }
        nonWorkingDaysRepository.save(nonWorkingDays);
        List<WorkingDays> daysToDelete = workingDaysRepository.findByEmployeeIdAndDateBetween(
                nonWorkingDays.getEmployeeId(), start, end);
        for (WorkingDays day : daysToDelete) {
            workingDaysRepository.delete(day);
        }
    }

    public void update(Long id, NonWorkingDays newData) {
        NonWorkingDays current = nonWorkingDaysRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));
        current.setEmployeeId(newData.getEmployeeId());
        current.setStartDate(newData.getStartDate());
        current.setEndDate(newData.getEndDate());
        current.setReason(newData.getReason());

        nonWorkingDaysRepository.save(current);
    }

    public void delete(Long id){
        nonWorkingDaysRepository.deleteById(id);
    }

    public List<NonWorkingDays> getAllByEmployeeId(Integer employeeId) {
        return nonWorkingDaysRepository.findByEmployeeId(employeeId);
    }
}
