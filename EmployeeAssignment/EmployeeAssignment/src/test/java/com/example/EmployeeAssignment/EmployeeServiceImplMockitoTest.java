package com.example.EmployeeAssignment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplMockitoTest {

    @Mock
    private EmployeeRepository repository;

    @Spy
    @InjectMocks
    private EmployeeServiceImpl service;

    @Captor
    private ArgumentCaptor<Employee> employeeCaptor;

    @Test
    void testFindByIdReturnsEmployee() {
        Employee employee = new Employee(1, "Aarav", "Engineering", 120000.0);
        when(repository.findById(1)).thenReturn(Optional.of(employee));

        Employee result = service.findById(1);

        assertEquals("Aarav", result.getName());
        verify(repository, times(1)).findById(1);
        verify(repository, never()).save(any(Employee.class));
    }

    @Test
    void testFindByIdThrowsWhenMissing() {
        when(repository.findById(99)).thenThrow(new EmployeeNotFoundException("Employee not found with id: 99"));

        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99));
        verify(repository).findById(99);
    }

    @Test
    void testFindByIdAnswersDynamically() {
        when(repository.findById(anyInt())).thenAnswer(invocation -> {
            int id = invocation.getArgument(0);
            return Optional.of(new Employee(id, "Generated-" + id, "QA", 65000.0 + id));
        });

        Employee result = service.findById(7);

        assertEquals("Generated-7", result.getName());
        assertEquals(65007.0, result.getSalary());
    }

    @Test
    void testAddEmployeeCallsSaveOnce() {
        Employee input = new Employee(2, "Isha", "Finance", 88000.0);
        when(repository.save(any(Employee.class))).thenReturn(input);

        service.addEmployee(input);

        verify(repository, times(1)).save(any(Employee.class));
    }

    @Test
    void testAddEmployeeCapturesSavedEmployee() {
        Employee input = new Employee(3, "Rohan", "Product", 97000.0);
        when(repository.save(any(Employee.class))).thenReturn(input);

        service.addEmployee(input);

        verify(repository).save(employeeCaptor.capture());
        Employee captured = employeeCaptor.getValue();
        assertEquals("Rohan", captured.getName());
        assertEquals("Product", captured.getDepartment());
    }

    @Test
    void testDeleteEmployeeDoNothing() {
        doNothing().when(repository).deleteById(4);

        service.deleteEmployee(4);

        verify(repository, times(1)).deleteById(4);
    }

    @Test
    void testDeleteEmployeeDoThrow() {
        doThrow(new IllegalStateException("Delete failed")).when(repository).deleteById(5);

        assertThrows(IllegalStateException.class, () -> service.deleteEmployee(5));
        verify(repository).deleteById(5);
    }

    @Test
    void testDeleteEmployeeDoAnswer() {
        doAnswer(invocation -> {
            int id = invocation.getArgument(0);
            assertEquals(6, id);
            return null;
        }).when(repository).deleteById(anyInt());

        service.deleteEmployee(6);

        verify(repository).deleteById(6);
    }

    @Test
    void testGetSalaryByIdUsesSpy() {
        doReturn(222222.0).when(service).getSalaryById(11);

        double salary = service.getSalaryById(11);

        assertEquals(222222.0, salary);
        verify(service).getSalaryById(11);
        verify(repository, never()).findById(11);
    }
}

