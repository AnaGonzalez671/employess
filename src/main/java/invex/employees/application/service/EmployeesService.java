package invex.employees.application.service;

import invex.employees.application.port.in.PostEmployeesUseCase;
import invex.employees.application.port.in.DeleteEmployeeUserCase;
import invex.employees.application.port.in.GetEmployeeUserCase;
import invex.employees.application.port.in.PutEmployeeUserCase;
import invex.employees.application.port.out.EmployeeRepositoryPort;
import invex.employees.domain.model.Employees;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeesService implements PostEmployeesUseCase, GetEmployeeUserCase, PutEmployeeUserCase, DeleteEmployeeUserCase {

    final String MSG_EMPLOYEE_NO_FOUND = "Employee not found with id ";
    final String MSG_EMPLOYEE_NAME_NO_FOUND = "Employee not found with name ";
    private final EmployeeRepositoryPort employeeRepositoryPort;

    public EmployeesService(EmployeeRepositoryPort employeeRepositoryPort) {
        this.employeeRepositoryPort = employeeRepositoryPort;
    }

    @Override
    public Optional<List<Employees>> getEmployees() {
        return employeeRepositoryPort.findAll();
    }

    @Override
    public Employees getEmployeeId(Long id) {
        return employeeRepositoryPort.getEmployeeId(id).orElseThrow(() -> new jakarta.persistence.EntityNotFoundException(MSG_EMPLOYEE_NO_FOUND + id));
    }

    @Override
    public List<Employees> postEmployees(List<Employees> employees) {
        return employeeRepositoryPort.postEmployees(employees);
    }

    @Override
    public Employees putEmployee(Employees employee, Long id) {
        employeeRepositoryPort.getEmployeeId(id).orElseThrow(() -> new jakarta.persistence.EntityNotFoundException(MSG_EMPLOYEE_NO_FOUND + id));
        Employees employeeUpdate= new Employees(
                id,employee.firstName(), employee.middleName(),employee.mothersLastName(), employee.fathersLastName(), employee.age(), employee.sex(), employee.dateOfBirth(), employee.positionId(),employee.status()
        );
        return employeeRepositoryPort.putEmployee(employeeUpdate, id);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepositoryPort.getEmployeeId(id).orElseThrow(() -> new jakarta.persistence.EntityNotFoundException(MSG_EMPLOYEE_NO_FOUND + id));
        employeeRepositoryPort.deleteEmployee(id);
    }

    @Override
    public Optional<List<Employees>> getEmployeeName(String firstName) {
       return Optional.of(employeeRepositoryPort.getEmployeeName(firstName).orElseThrow(() -> new EntityNotFoundException(MSG_EMPLOYEE_NAME_NO_FOUND + firstName)));

    }
}
