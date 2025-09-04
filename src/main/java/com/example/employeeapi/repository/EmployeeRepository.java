package com.example.employeeapi.repository;

import com.example.employeeapi.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends MongoRepository<Employee, String> {

    // Custom finder methods – Spring Data will implement automatically
    Optional<Employee> findByEmail(String email);

    List<Employee> findByDepartment(String department);
}
