package invex.employees.infrastructure.controller;

import invex.employees.application.dto.EmployeeRequest;
import invex.employees.application.dto.EmployeeResponse;
import invex.employees.application.port.in.PostEmployeesUseCase;
import invex.employees.application.port.in.DeleteEmployeeUserCase;
import invex.employees.application.port.in.GetEmployeeUserCase;
import invex.employees.application.port.in.PutEmployeeUserCase;
import invex.employees.domain.model.Employees;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/employees")
public class EmployeesController {

    private final PostEmployeesUseCase createEmployeesUseCase;
    private final GetEmployeeUserCase getEmployeeUserCase;
    private final PutEmployeeUserCase putEmployeeUserCase;
    private final DeleteEmployeeUserCase deleteEmployeeUserCase;
    final String  SWAGGER_VALUE_EMPLOYEE= "{\"employee_id\": 123, \"first_name\": \"first_name\"" + ", \"first_name\": \"first_name\""+ ", \"middle_name\": \"middle_name\""+
            ", \"mothers_last_name\": \"mothers_last_name\""+", \"fathers_last_name\": \"fathers_last_name\""+
            ", \"age\": 18"+", \"sex\": \"F\""+", \"date_of_birth\": \"1990-01-01\""+", \"position_id\": 1"+
            ", \"date_created\": \"1990-01-01\""+  ", \"status\": true}";

    public EmployeesController(PostEmployeesUseCase createEmployeesUseCase, GetEmployeeUserCase getEmployeeUserCase, PutEmployeeUserCase putEmployeeUserCase, DeleteEmployeeUserCase deleteEmployeeUserCase) {
        this.createEmployeesUseCase = createEmployeesUseCase;
        this.getEmployeeUserCase = getEmployeeUserCase;
        this.putEmployeeUserCase = putEmployeeUserCase;
        this.deleteEmployeeUserCase = deleteEmployeeUserCase;
    }

    @Operation(summary = "Get employees from the BD")
    @ApiResponse(responseCode = "200", description = "SUCCESS",content = @Content(mediaType = "application/json",schema = @Schema(implementation = EmployeeResponse.class),  examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = "["+SWAGGER_VALUE_EMPLOYEE+"]")))
    @GetMapping
    public ResponseEntity<?> getEmployees(){
        final Optional<List<Employees>> employees= getEmployeeUserCase.getEmployees();
        return ResponseEntity.status(HttpStatus.OK).body(employees);
    }


    @Operation(summary = "Get employees  by ID from the BD")
    @ApiResponse(responseCode = "200", description = "SUCCESS", content = @Content(mediaType = "", schema = @Schema(implementation = EmployeeResponse.class),examples = @io.swagger.v3.oas.annotations.media.ExampleObject( value = SWAGGER_VALUE_EMPLOYEE )))
    @GetMapping("{id}")
    public ResponseEntity<?> getEmployeeId(@PathVariable Long id){
        Employees employee = getEmployeeUserCase.getEmployeeId(id);
        EmployeeResponse employeeResponse =new EmployeeResponse(
                employee.id(), employee.firstName(),  employee.middleName(),employee.mothersLastName(),employee.fathersLastName(),employee.age(), employee.sex(),  employee.dateOfBirth(),employee.positionId(), employee.status()
        );
        return ResponseEntity.status(HttpStatus.OK).body(employeeResponse);
    }

    @Operation(summary = "Post employees")
    @ApiResponse(responseCode = "201", description = "CREATED", content = @Content(mediaType = "application/json",schema = @Schema(implementation = EmployeeResponse.class),examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = "["+SWAGGER_VALUE_EMPLOYEE+"]")))
    @PostMapping
    public ResponseEntity<?> postEmployee(@Valid @RequestBody List<EmployeeRequest> employeesRequests){
        List<Employees> employees = employeesRequests.stream()
                .map(empRequest -> new Employees(
                        null, empRequest.firstName(), empRequest.middleName(), empRequest.mothersLastName(), empRequest.fathersLastName(), empRequest.age(), empRequest.sex(),  empRequest.dateOfBirth(), empRequest.positionId(), empRequest.status()
                )) .collect(Collectors.toList());
        final List<Employees> employeesSave= createEmployeesUseCase.postEmployees(employees);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeesSave);
    }


    @Operation(summary = "Put employees")
    @ApiResponse(responseCode = "200", description = "SUCCESS", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeResponse.class),   examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = SWAGGER_VALUE_EMPLOYEE)))
    @PutMapping("{id}")
    public ResponseEntity<?> putEmployeeId(@Valid @RequestBody EmployeeRequest employeeRequest, @PathVariable("id") Long id){
        Employees employee = new Employees(
                id,  employeeRequest.firstName(), employeeRequest.middleName(), employeeRequest.mothersLastName(), employeeRequest.fathersLastName(), employeeRequest.age(), employeeRequest.sex(),employeeRequest.dateOfBirth(), employeeRequest.positionId(),  employeeRequest.status()
        );
        Employees employeesUpdate = putEmployeeUserCase.putEmployee(employee, id);
        return ResponseEntity.status(HttpStatus.OK).body(employeesUpdate);
    }


    @Operation(summary = "Delete employees")
    @ApiResponse(responseCode = "200", description = "SUCCESS", content = @Content(mediaType = "text/plain", schema = @Schema(implementation = EmployeeResponse.class), examples = @io.swagger.v3.oas.annotations.media.ExampleObject(value = "Deleted Successfully" ) ))
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployeeId(@PathVariable("id") Long id) {
        deleteEmployeeUserCase.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


    @Operation(summary = "Get employees  by NAME from the BD")
    @ApiResponse(responseCode = "200", description = "SUCCESS", content = @Content(mediaType = "", schema = @Schema(implementation = EmployeeResponse.class),examples = @io.swagger.v3.oas.annotations.media.ExampleObject( value = SWAGGER_VALUE_EMPLOYEE) ))
    @GetMapping("/search")
    public ResponseEntity<?> getEmployeeName(@RequestParam String firstName){
        final Optional<List<Employees>> employees= getEmployeeUserCase.getEmployeeName(firstName);
        return ResponseEntity.status(HttpStatus.OK).body(employees);
    }
}
