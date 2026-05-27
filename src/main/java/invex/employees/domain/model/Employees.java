package invex.employees.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record Employees(
        Long id,
        String firstName,
        String middleName,
        String mothersLastName,
        String fathersLastName,
        int age,
        char sex,
        LocalDate dateOfBirth,
        int positionId,
        boolean status
) {
}
