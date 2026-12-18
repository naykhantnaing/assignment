package com.bib.assignment2.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bib.assignment2.dto.EmployeeViewDto;
import com.bib.assignment2.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

    Optional<Employee> findByEmailIgnoreCase(String email);

    @Query("SELECT new com.bib.assignment2.dto.EmployeeViewDto("
        + "e.id, e.name, e.email, e.role, d.dept_name) FROM Employee e LEFT JOIN e.dept d")
    List<EmployeeViewDto> findAllEmployeeDetails();

    @Query("SELECT e FROM Employee e WHERE e.role = :role ")
    List<Employee> findByRole(@Param("role") String role);

    List<Employee> findByRoleIgnoreCase(String role);

}
