package com.bib.assignment2.service;

import java.util.List;
import java.util.Optional;

import com.bib.assignment2.dto.EmployeeViewDto;
import com.bib.assignment2.model.Employee;

public interface EmployeeService {

    List<EmployeeViewDto> allEmployee();

    List<Employee> findEmployeeWithMemberRole();

    List<Employee> findEmployeeWithManagerRole();

    void addEmployee(Employee e);

    Optional<Employee> findById(Integer id);

    void updateEmployee(Employee e);

    void dropEmployee(Integer id);
}
