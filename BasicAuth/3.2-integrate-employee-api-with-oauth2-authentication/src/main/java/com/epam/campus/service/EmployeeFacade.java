package com.epam.campus.service;

import com.epam.campus.dto.EmployeeWithWeatherDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class EmployeeFacade {
    private final EmployeeService employeeService;
    private final WeatherService weatherService;

    public EmployeeFacade(EmployeeService employeeService, WeatherService weatherService) {
        this.employeeService = employeeService;
        this.weatherService = weatherService;
    }

    public Mono<EmployeeWithWeatherDTO> getEmployeeWithWeather(Long id, double latitude, double longitude) {
        return Mono.fromCallable(() -> employeeService.getEmployeeById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(emp ->
                        weatherService.getWeather(latitude, longitude)
                                .map(weather -> new EmployeeWithWeatherDTO(emp, weather))
                                .onErrorResume(ex -> Mono.just(new EmployeeWithWeatherDTO(emp, null)))
                );
    }
}

