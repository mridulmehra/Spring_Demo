package com.epam.campus.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JacksonXmlRootElement(localName = "Employee")
@Schema(name = "Employee", description = "Employee request/response payload")
public class EmployeeWithWeatherDTO {

    @Schema(description = "Unique employee ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Employee full name", example = "John Doe", maxLength = 50)
    private String name;

    @Schema(description = "Employee email address", example = "john.doe@company.com", maxLength = 50)
    private String email;

    @Schema(description = "Weather Report")
    private WeatherResponse weather;

    public EmployeeWithWeatherDTO(EmployeeDTO emp, WeatherResponse weather) {
        this.id = emp.getId();
        this.name = emp.getName();
        this.email = emp.getEmail();
        this.weather = weather;
    }
}

