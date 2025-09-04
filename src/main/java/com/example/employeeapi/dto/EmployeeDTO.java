package com.example.employeeapi.dto;

import com.example.employeeapi.model.Gender;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeDTO {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    @NotNull(message = "salary is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "salary must be > 0")
    private BigDecimal salary;

    @NotBlank(message = "department is required")
    private String department;

    @NotNull(message = "dateOfBirth is required")
    @Past(message = "dateOfBirth must be in the past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    @NotNull(message = "gender is required")
    private Gender gender;

    public EmployeeDTO() {}

    public EmployeeDTO(String name, String email, BigDecimal salary, String department, LocalDate dateOfBirth, Gender gender) {
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.department = department;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
    }

    // getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
}
