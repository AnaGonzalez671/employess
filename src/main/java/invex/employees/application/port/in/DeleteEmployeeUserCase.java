package invex.employees.application.port.in;

import invex.employees.domain.model.Employees;

public interface DeleteEmployeeUserCase {
    void deleteEmployee(Long id);
}
