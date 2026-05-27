package invex.employees.infrastructure.persistance;

import invex.employees.application.port.out.EmployeeRepositoryPort;
import invex.employees.domain.model.Employees;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaEmployeesRepositoryAdapter  implements EmployeeRepositoryPort {

    private final SpringEmployeesRepository springEmployeesRepository;

    public JpaEmployeesRepositoryAdapter(SpringEmployeesRepository springEmployeesRepository) {
        this.springEmployeesRepository = springEmployeesRepository;
    }

    @Override
    public Optional<List<Employees>> findAll() {
        List<EmployeeEntity> employeesEntity = springEmployeesRepository.findAll();
        return toOptionalEmployees(employeesEntity);
    }

    @Override
    public Optional<Employees> getEmployeeId(Long id) {
         return springEmployeesRepository.findById(id)
                .map(this::toEmployyeDomain);
    }

    @Override
    public List<Employees> postEmployees(List<Employees> employees) {
        List<EmployeeEntity> employeesEntity = toEmployeesEntity(employees);
        final List<EmployeeEntity> employeesSave = springEmployeesRepository.saveAll(employeesEntity);
        return toEmployees(employeesSave);
    }

    @Override
    public Employees putEmployee(Employees employee, Long id) {
        EmployeeEntity employeesEntity = toEmployyeEntity(employee);
        final EmployeeEntity employeeUpdate = springEmployeesRepository.save(employeesEntity);
        return toEmployyeDomain(employeeUpdate);
    }

    @Override
    public void deleteEmployee(Long id) {
        springEmployeesRepository.deleteById(id);
    }

    @Override
    public Optional<List<Employees>> getEmployeeName(String firstName) {
        List<EmployeeEntity> employeesEntity = springEmployeesRepository.findByFirstName(firstName);
        return  toOptionalEmployees(employeesEntity);
    }

    private Employees toEmployyeDomain(EmployeeEntity entityEmployee) {
        return new Employees(entityEmployee.getId(),entityEmployee.getFirstName(),entityEmployee.getMiddleName(), entityEmployee.getMothersLastName(), entityEmployee.getFathersLastName(), entityEmployee.getAge(), entityEmployee.getSex(), entityEmployee.getDateOfBirth(), entityEmployee.getPositionId(), entityEmployee.isStatus());
    }

    private EmployeeEntity toEmployyeEntity(Employees employee) {
        EmployeeEntity entityEmployee = new EmployeeEntity();
        entityEmployee.setId(employee.id());
        entityEmployee.setFirstName(employee.firstName());
        entityEmployee.setMiddleName(employee.middleName());
        entityEmployee.setMothersLastName(employee.mothersLastName());
        entityEmployee.setFathersLastName(employee.fathersLastName());
        entityEmployee.setAge(employee.age());
        entityEmployee.setSex(employee.sex());
        entityEmployee.setDateOfBirth(employee.dateOfBirth());
        entityEmployee.setPositionId(employee.positionId());
        entityEmployee.setStatus(employee.status());
        return entityEmployee;
    }

    private Optional<List<Employees>> toOptionalEmployees(List<EmployeeEntity> employeesEntity){
        return Optional.ofNullable(employeesEntity)
                .filter(list -> !list.isEmpty())
                .map(list -> list.stream()
                        .map(employeeF -> {
                                    return  new Employees(employeeF.getId(), employeeF.getFirstName(), employeeF.getMiddleName(), employeeF.getMothersLastName(), employeeF.getFathersLastName(), employeeF.getAge(), employeeF.getSex(), employeeF.getDateOfBirth(), employeeF.getPositionId(), employeeF.isStatus());
                                }
                        )
                        .collect(Collectors.toList()));
    }

    private  List<EmployeeEntity> toEmployeesEntity(List<Employees> employees){
        return  employees.stream()
                .map(empRequest -> new EmployeeEntity(
                        empRequest.id(), empRequest.firstName(), empRequest.middleName(), empRequest.mothersLastName(), empRequest.fathersLastName(), empRequest.age(), empRequest.sex(),  empRequest.dateOfBirth(), empRequest.positionId(), empRequest.status()
                ))
                .collect(Collectors.toList());
    }

    private  List<Employees> toEmployees( List<EmployeeEntity> employeesEntity){
        return employeesEntity.stream()
                .map(empRequest -> new Employees(
                        empRequest.getId(), empRequest.getFirstName(),empRequest.getMiddleName(), empRequest.getMothersLastName(),empRequest.getFathersLastName(),empRequest.getAge(), empRequest.getSex(), empRequest.getDateOfBirth(), empRequest.getPositionId(),  empRequest.isStatus()
                ))
                .collect(Collectors.toList());
    }

}
