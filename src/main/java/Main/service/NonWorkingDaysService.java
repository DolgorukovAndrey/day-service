package Main.service;

import Main.entity.NonWorkingDays;
import Main.repository.NonWorkingDaysRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
public class NonWorkingDaysService {
    private final NonWorkingDaysRepository nonWorkingDaysRepository;

    @Autowired
    public NonWorkingDaysService(NonWorkingDaysRepository nonWorkingDaysRepository) {
        this.nonWorkingDaysRepository = nonWorkingDaysRepository;
    }

    public void create(NonWorkingDays nonWorkingDays) {
        nonWorkingDaysRepository.save(nonWorkingDays);
    }

    public void update(Long id, NonWorkingDays newData) {
        NonWorkingDays current = nonWorkingDaysRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));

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
