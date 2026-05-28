package re.dgnl.it211_session13_miniprj.repository;


import org.springframework.stereotype.Repository;
import re.dgnl.it211_session13_miniprj.exception.ResourceNotFoundException;
import re.dgnl.it211_session13_miniprj.model.entity.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(6);

    public EmployeeRepository() {
        // Dữ liệu mẫu theo SRS
        employees.add(new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0));
        employees.add(new Employee(2L, "Tran Thi B", "Human Resources", 12000000.0));
        employees.add(new Employee(3L, "Le Van C", "Finance", 13500000.0));
        employees.add(new Employee(4L, "Pham Thi D", "Marketing", 11000000.0));
        employees.add(new Employee(5L, "Hoang Van E", "Engineering", 18000000.0));
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(idGenerator.getAndIncrement());
            employees.add(employee);
        } else {
            deleteById(employee.getId());
            employees.add(employee);
        }
        return employee;
    }

    public void deleteById(Long id) {
        boolean removed = employees.removeIf(e -> e.getId().equals(id));
        if (!removed) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
    }
}