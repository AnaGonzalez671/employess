package invex.employees.infrastructure.persistance;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringEmployeesRepository  extends JpaRepository<EmployeeEntity,Long> {
    List<EmployeeEntity> findByFirstName(String firstName);
}
