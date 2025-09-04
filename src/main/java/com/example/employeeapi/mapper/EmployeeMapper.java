package com.example.employeeapi.mapper;

import com.example.employeeapi.dto.EmployeeDTO;
import com.example.employeeapi.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        Employee e = new Employee();
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e.setSalary(dto.getSalary());
        e.setDepartment(dto.getDepartment());
        e.setDateOfBirth(dto.getDateOfBirth());
        e.setGender(dto.getGender());
        return e;
    }

    public void updateEntity(EmployeeDTO dto, Employee e) {
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e.setSalary(dto.getSalary());
        e.setDepartment(dto.getDepartment());
        e.setDateOfBirth(dto.getDateOfBirth());
        e.setGender(dto.getGender());
    }
}
