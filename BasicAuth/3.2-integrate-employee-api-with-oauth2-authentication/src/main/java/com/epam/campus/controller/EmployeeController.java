package com.epam.campus.controller;

import com.epam.campus.dto.EmployeeDTO;
import com.epam.campus.dto.EmployeeWithWeatherDTO;
import com.epam.campus.exception.handler.ErrorResponse;
import com.epam.campus.service.EmployeeFacade;
import com.epam.campus.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Duration;

@RestController
@RequestMapping("/employees")
@Validated
@Tag(name = "Employees", description = "Operations for creating, retrieving, updating, and deleting employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeFacade employeeFacade;

    public EmployeeController(EmployeeService employeeService, EmployeeFacade employeeFacade) {
        this.employeeService = employeeService;
        this.employeeFacade = employeeFacade;
    }

    @PostMapping(consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    @Operation(summary = "Create employee", description = "Creates a new employee record.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee created successfully",
                    content = @Content(schema = @Schema(implementation = EmployeeDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid employee payload",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Employee with same email already exists",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO employee) {
        return ResponseEntity.ok(employeeService.saveEmployee(employee));
    }

    @GetMapping(produces = {"application/json", "application/xml"})
    @Operation(summary = "List employees", description = "Returns employees using page and size pagination.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employees fetched successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = EmployeeDTO.class)))),
            @ApiResponse(responseCode = "400", description = "Invalid pagination parameters",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Page<EmployeeDTO>> getAllEmployees(
            @Parameter(description = "Zero-based page index", example = "0")
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @Parameter(description = "Page size (maximum 10)", example = "5")
            @RequestParam(defaultValue = "5") @Max(10) int size,
            @RequestParam(defaultValue = "id")
            @Pattern(regexp = "^(?i)idnameemail$", message = "Must be sorted by id or name or email ") String sortBy,
            @RequestParam(defaultValue = "ASC")
            @Pattern(regexp = "^(?i)ASCDESC$", message = "Must be sorted my ASC or DESC") String sortDir,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) BigDecimal minSalary,
            @RequestParam(required = false) BigDecimal maxSalary
    ) {
        return ResponseEntity.ok(employeeService.getAllEmployee(page, size, sortBy, sortDir, department, minSalary, maxSalary));
    }

    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    @Operation(summary = "Get employee by ID", description = "Returns a single employee for the provided ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee found",
                    content = @Content(schema = @Schema(implementation = EmployeeDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid employee ID",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Employee not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EmployeeDTO> getEmployeeById(
            @Parameter(description = "Employee ID", example = "1") @PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @Value("${weather.api.timeout}") int timeout;

    @GetMapping(value = "/{id}/with-weather", produces = {"application/json", "application/xml"})
    @Operation(summary = "Get employee with weather", description = "Returns employee details enriched with weather data.")
    public ResponseEntity<EmployeeWithWeatherDTO> getEmployeeWithWeather(
            @PathVariable Long id,
            @RequestParam @Min(value = -90, message = "Latitude must be >= -90") @Max(value = 90, message = "Latitude must be <= 90") double latitude,
            @RequestParam @Min(value = -180, message = "Longitude must be >= -180") @Max(value = 180, message = "Longitude must be <= 180") double longitude
    ) {
        EmployeeWithWeatherDTO response = employeeFacade
                .getEmployeeWithWeather(id, latitude, longitude)
                .timeout(Duration.ofSeconds(timeout))
                .block();
        return ResponseEntity.ok(response);
    }

    @PutMapping(value = "/{id}", consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    @Operation(summary = "Update employee", description = "Updates an existing employee record by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee updated successfully",
                    content = @Content(schema = @Schema(implementation = EmployeeDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid employee ID or payload",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Employee not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Employee with same email already exists",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @Parameter(description = "Employee ID", example = "1") @PathVariable @Min(1) Long id,
            @Valid @RequestBody EmployeeDTO employee) {
        return ResponseEntity.ok(employeeService.updateEmployeeById(id, employee));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete employee", description = "Deletes an employee record by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Employee deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid employee ID",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Employee not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteEmployee(
            @Parameter(description = "Employee ID", example = "1") @PathVariable @Min(1) Long id) {
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.noContent().build();
    }
}

