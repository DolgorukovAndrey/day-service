package Main.conrtoller;

import Main.entity.WorkingDays;
import Main.service.WorkingDaysService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/working-days")
public class WorkingDaysController {

    private final WorkingDaysService service;

    public WorkingDaysController(WorkingDaysService service) {
        this.service = service;
    }

    @GetMapping("/employee/{employeeId}")
    public List<WorkingDays> getAllByEmployeeId(@PathVariable Integer employeeId) {
        return service.getAllByEmployeeId(employeeId);
    }

    @PostMapping
    public void create(@RequestBody WorkingDays workingDays) {
        service.create(workingDays);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody WorkingDays newData) {
        service.update(id, newData);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("/fillAll")
    public void fillAll() {
        service.fillAllActiveEmployees(LocalDate.now());
    }
}