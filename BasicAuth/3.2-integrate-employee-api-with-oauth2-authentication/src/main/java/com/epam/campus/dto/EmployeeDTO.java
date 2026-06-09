package com.epam.campus.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@JacksonXmlRootElement(localName = "Employee")
@Schema(name = "Employee", description = "Employee request/response payload")
public class EmployeeDTO {

    @Schema(description = "Unique employee ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must be <= 50 characters")
    @Schema(description = "Employee full name", example = "John Doe", maxLength = 50)
    private String name;

    @NotBlank(message = "Email is required")
    @Size(max = 50, message = "Email must be <= 50 characters")
    @Email(message = "Invalid email format")
    @Schema(description = "Employee email address", example = "john.doe@company.com", maxLength = 50)
    private String email;

    @NotBlank(message = "Department is required")
    @Size(max = 50, message = " must be <= 50 characters")
    @Schema(description = "Employee department name", example = "Manager", maxLength = 50)
    private String department;

    @NotNull(message = "Salary is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    @Schema(description = "Employee Salary amount", example = "2000.00", minLength = 1)
    private BigDecimal salary;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be >= 8 characters")
    @Schema(description = "Employee account password", example = "Secret@123", minLength = 8, accessMode = Schema.AccessMode.WRITE_ONLY)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    public EmployeeDTO() {
    }

    public EmployeeDTO(Long id, String name, String email, String department, BigDecimal salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }
    //Add equals and Hashcode Contract below


}

