package com.example.employeeapi.service;

import com.example.employeeapi.dto.EmployeeDTO;
import com.example.employeeapi.mapper.EmployeeMapper;
import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<Employee> findAll(String department) {
        return (department == null || department.isBlank())
                ? repository.findAll()
                : repository.findByDepartment(department);
    }

    public Employee getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
    }

    public Employee create(EmployeeDTO dto) {
        // unique email is enforced in DB via @Indexed(unique=true); we still check early for nicer error
        repository.findByEmail(dto.getEmail()).ifPresent(e -> {
            throw new DuplicateKeyException("Email already exists: " + dto.getEmail());
        });
        Employee e = mapper.toEntity(dto);
        return repository.save(e);
    }

    public Employee update(String id, EmployeeDTO dto) {
        Employee existing = getById(id);
        mapper.updateEntity(dto, existing);
        return repository.save(existing);
    }

    public void delete(String id) {
        Employee e = getById(id);
        repository.delete(e);
    }
}
