package Main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
@Table(name = "Working_days")
public class WorkingDays {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "employee_id", nullable = false)
    private Integer employeeId;

    @NotNull(message = "Поле даты не может быть пустым")
    @Column(name = "date_work", nullable = false)
    private LocalDate dateWork;

    @NotNull(message = "Количество рабочих часов не может быть пустым")
    @Min(value = 0, message = "Количество рабочих часов должно быть больше 0")
    @Max(value = 12, message = "Количество рабочих часов должно быть меньше 12")
    @Column(name = "count_hours", nullable = false)
    private Integer countHours;

    public WorkingDays() {
    }

    public WorkingDays(Integer employeeId, LocalDate dateWork, Integer countHours) {
        this.employeeId = employeeId;
        this.dateWork = dateWork;
        this.countHours = countHours;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getDateWork() {
        return dateWork;
    }

    public void setDateWork(LocalDate dateWork) {
        this.dateWork = dateWork;
    }

    public Integer getCountHours() {
        return countHours;
    }

    public void setCountHours(Integer countHours) {
        this.countHours = countHours;
    }

    @Override
    public String toString() {
        return "WorkingDays{" +
                "id=" + id +
                ", employeeId=" + employeeId +
                ", date=" + dateWork +
                ", countHours=" + countHours + "}";
    }
}

