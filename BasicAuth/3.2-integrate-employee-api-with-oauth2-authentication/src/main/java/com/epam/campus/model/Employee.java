package com.epam.campus.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Entity
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    @Setter
    @Column(nullable = false)
    private String department;

    @Setter
    @Column
    private BigDecimal salary;

    @Setter
    @Column(nullable = false)
    private String password;

    public void setEmail(String email) {
        this.email = email == null? null : email.trim();
    }

    public Employee(String name, String email, String department, BigDecimal salary, String password) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.password = password;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", password='[PROTECTED]'" +
                '}';
    }
    
}

