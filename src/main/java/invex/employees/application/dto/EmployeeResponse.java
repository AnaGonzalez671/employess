package invex.employees.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Employee Model")
public record EmployeeResponse (
        Long id,
        String firstName,
        String middleName,
        String mothersLastName,
        String fathersLastName,
        int age,
        char sex,
        LocalDate dateOfBirth,
        int positionId,
        boolean status){
}
