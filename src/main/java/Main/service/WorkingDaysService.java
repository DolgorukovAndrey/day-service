package Main.service;

import Main.entity.WorkingDays;
import Main.repository.WorkingDaysRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class WorkingDaysService {
    private final WorkingDaysRepository workingDaysRepository;

    @Autowired
    public WorkingDaysService(WorkingDaysRepository workingDaysRepository) {
        this.workingDaysRepository = workingDaysRepository;
    }

    public void create(WorkingDays workingDays) {
        workingDaysRepository.save(workingDays);
    }

    public void update(Long id, WorkingDays newData) {
        WorkingDays current = workingDaysRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));

        current.setDateWork(newData.getDateWork());
        current.setCountHours(newData.getCountHours());

        workingDaysRepository.save(current);
    }

    public void delete(Long id){
        workingDaysRepository.deleteById(id);
    }

    public List<WorkingDays> getAllByEmployeeId(Integer employeeId) {
        return workingDaysRepository.findByEmployeeId(employeeId);
    }


}
