package invex.employees.application.port.in;

import invex.employees.domain.model.Employees;

import java.util.List;
import java.util.Optional;

public interface GetEmployeeUserCase {
    Optional<List<Employees>> getEmployees();
    Employees getEmployeeId(Long id);
    Optional<List<Employees>> getEmployeeName(String firstName);

}
