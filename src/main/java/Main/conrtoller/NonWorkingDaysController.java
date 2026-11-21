package Main.conrtoller;

import Main.entity.NonWorkingDays;
import Main.service.NonWorkingDaysService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/non-working-days")
public class NonWorkingDaysController {

    private final NonWorkingDaysService service;

    public NonWorkingDaysController(NonWorkingDaysService service) {
        this.service = service;
    }

    @GetMapping("/employee/{employeeId}")
    public List<NonWorkingDays> getAllByEmployeeId(@PathVariable Integer employeeId) {
        return service.getAllByEmployeeId(employeeId);
    }

    @PostMapping
    public void create(@RequestBody NonWorkingDays nonWorkingDays) {
        service.create(nonWorkingDays);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody NonWorkingDays newData) {
        service.update(id, newData);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}