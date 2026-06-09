package com.epam.campus.service;

import com.epam.campus.dto.EmployeeDTO;
import com.epam.campus.exception.DuplicateResourceException;
import com.epam.campus.exception.ResourceNotFoundException;
import com.epam.campus.model.Employee;
import com.epam.campus.repository.EmployeeRepository;
import com.epam.campus.specification.EmployeeSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public EmployeeDTO saveEmployee(EmployeeDTO employeeDto) {
        if (employeeRepository.existsByNameIgnoreCase(employeeDto.getName())) {
            throw new DuplicateResourceException("Employee name must be unique");
        }
        if (employeeRepository.existsByEmailIgnoreCase(employeeDto.getEmail())) {
            throw new DuplicateResourceException("Employee email must be unique");
        }
        Employee employee = mapToEntity(employeeDto);
        employee.setPassword(passwordEncoder.encode(employeeDto.getPassword()));
        return mapToDTO(employeeRepository.save(employee));
    }

    public Page<EmployeeDTO> getAllEmployee(int page, int size, String sortBy, String sortDir,
                                            String department, BigDecimal minSalary, BigDecimal maxSalary) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Specification<Employee> spec = EmployeeSpecifications.filterEmployee(department, minSalary, maxSalary);
        return employeeRepository.findAll(spec, pageable).map(this::mapToDTO);
    }

    public EmployeeDTO getEmployeeById(Long id) {
        return mapToDTO(employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found " + id)));
    }

    public EmployeeDTO updateEmployeeById(Long id, EmployeeDTO newEmployee) {
        if (employeeRepository.existsByNameIgnoreCaseAndIdNot(newEmployee.getName().trim(), id)) {
            throw new DuplicateResourceException("Employee name must be unique");
        }
        if (employeeRepository.existsByEmailIgnoreCaseAndIdNot(newEmployee.getEmail().trim(), id)) {
            throw new DuplicateResourceException("Employee email must be unique");
        }
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found" + id));
        employee.setName(newEmployee.getName().trim());
        employee.setEmail(newEmployee.getEmail().trim());
        employee.setDepartment(newEmployee.getDepartment().trim());
        employee.setSalary(newEmployee.getSalary());
        employee.setPassword(passwordEncoder.encode(newEmployee.getPassword()));
        return mapToDTO(employeeRepository.save(employee));
    }

    public void deleteEmployeeById(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found " + id);
        }
        employeeRepository.deleteById(id);
    }

    private EmployeeDTO mapToDTO(Employee emp) {
        return new EmployeeDTO(emp.getId(), emp.getName(), emp.getEmail(), emp.getDepartment(), emp.getSalary());
    }

    private Employee mapToEntity(EmployeeDTO dto) {
        return new Employee(dto.getName(), dto.getEmail(), dto.getDepartment(), dto.getSalary(),
                passwordEncoder.encode(dto.getPassword()));
    }
}

