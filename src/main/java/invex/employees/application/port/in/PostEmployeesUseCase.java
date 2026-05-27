package invex.employees.application.port.in;

import invex.employees.domain.model.Employees;

import java.util.List;

public interface PostEmployeesUseCase {
    List<Employees> postEmployees(List<Employees> employees);
}
