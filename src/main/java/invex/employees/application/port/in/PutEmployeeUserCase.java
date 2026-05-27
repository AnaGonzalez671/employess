package invex.employees.application.port.in;
import invex.employees.domain.model.Employees;

public interface PutEmployeeUserCase {
    Employees putEmployee(Employees employee, Long id);
}
