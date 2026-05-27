package invex.employees.application.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDate;

public record EmployeeRequest (
        String firstName,
        String middleName,
        String mothersLastName,
        String fathersLastName,
        @Min(value = 18, message = "Age must be at least 18")
        @Max(value = 90, message = "Age cannot exceed 90")
        int age,
        char sex,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        LocalDate dateOfBirth,
        int positionId,
        boolean status) {
}
