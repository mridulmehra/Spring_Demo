package com.epam.campus.specification;

import com.epam.campus.model.Employee;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecifications {

    public static Specification<Employee> filterEmployee(String department, BigDecimal minSalary, BigDecimal maxSalary) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (department != null) {
                predicates.add(cb.equal(root.get("department"), department));
            }
            if (minSalary != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("salary"), minSalary));
            }
            if (maxSalary != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("salary"), maxSalary));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

