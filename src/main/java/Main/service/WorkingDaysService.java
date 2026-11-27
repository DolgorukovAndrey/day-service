package Main.service;

import Main.entity.NonWorkingDays;
import Main.entity.WorkingDays;
import Main.repository.NonWorkingDaysRepository;
import Main.repository.WorkingDaysRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class WorkingDaysService {
    private final WorkingDaysRepository workingDaysRepository;
    private final NonWorkingDaysRepository nonWorkingDaysRepository;
    private final RestTemplate restTemplate;
    @Autowired
    public WorkingDaysService(WorkingDaysRepository workingDaysRepository, RestTemplate restTemplate,
                              NonWorkingDaysRepository nonWorkingDaysRepository) {
        this.workingDaysRepository = workingDaysRepository;
        this.restTemplate = restTemplate;
        this.nonWorkingDaysRepository = nonWorkingDaysRepository;
    }

    public void create(WorkingDays workingDays) {
        Integer employeeId = workingDays.getEmployeeId();
        LocalDate dateWork = workingDays.getDateWork();

        if (workingDaysRepository.existsByEmployeeIdAndDateWork(employeeId, dateWork)) {
            throw new RuntimeException("Рабочий день на эту дату уже существует");
        }
        if (nonWorkingDaysRepository.isEmployeeInNonWorkingDay(employeeId, dateWork)) {
            throw new RuntimeException("Сотрудник в отпуске или на больничном, рабочий день не может быть создан");
        }

        workingDaysRepository.save(workingDays);
    }

    public void update(Long id, WorkingDays newData) {
        WorkingDays current = workingDaysRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));
        current.setEmployeeId(newData.getEmployeeId());
        current.setDateWork(newData.getDateWork());
        current.setCountHours(newData.getCountHours());

        workingDaysRepository.save(current);
    }

    public void delete(Long id) {
        workingDaysRepository.deleteById(id);
    }

    public List<WorkingDays> getAllByEmployeeId(Integer employeeId) {
        return workingDaysRepository.findByEmployeeId(employeeId);
    }

    public void fillAllActiveEmployees(LocalDate dateWork) {
        String url = "http://localhost:8081/api/employees/activeId";
        Integer[] activeId = restTemplate.getForObject(url, Integer[].class);

        if (activeId == null) {
            return;
        }

        WorkingDays workingDays = new WorkingDays();
        workingDays.setCountHours(8);
        for (Integer id : activeId) {
            workingDays.setDateWork(dateWork);
            workingDays.setEmployeeId(id);
            create(workingDays);
        }
    }
}
