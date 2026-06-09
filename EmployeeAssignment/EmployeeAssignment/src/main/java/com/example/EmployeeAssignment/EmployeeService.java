package com.example.EmployeeAssignment;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee findById(int id);

    double getSalaryById(int id);

    void deleteEmployee(int id);
}