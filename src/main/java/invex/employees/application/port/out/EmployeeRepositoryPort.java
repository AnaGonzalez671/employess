package invex.employees.application.port.out;

import invex.employees.domain.model.Employees;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepositoryPort {
    Optional<List<Employees>> findAll();
    Optional<Employees> getEmployeeId(Long id);
    List<Employees> postEmployees(List<Employees> employees);
    Employees putEmployee(Employees employee, Long id);
    void deleteEmployee(Long id);
    Optional<List<Employees>> getEmployeeName(String firstName);
}
