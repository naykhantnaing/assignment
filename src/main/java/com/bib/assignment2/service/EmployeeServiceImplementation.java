package com.bib.assignment2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bib.assignment2.dto.EmployeeViewDto;
import com.bib.assignment2.model.Employee;
import com.bib.assignment2.repo.EmployeeRepository;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    private final PasswordEncoder passwordEncoder;
    private final EmployeeRepository employeeRepository;
    
    public EmployeeServiceImplementation(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

   @Override
   public List<EmployeeViewDto> allEmployee() {
      return employeeRepository.findAllEmployeeDetails();
   }

   public List<Employee> findEmployeeWithMemberRole() {
        return employeeRepository.findByRoleIgnoreCase("Member");
   }

   public List<Employee> findEmployeeWithManagerRole() {
        return employeeRepository.findByRoleIgnoreCase("Manager");
   }


   public void addEmployee(Employee e) {
      e.setRole(normalizeRole(e.getRole()));
      e.setPassword(passwordEncoder.encode(e.getPassword()));
      this.employeeRepository.save(e);
   }

   public Optional<Employee> findById(int id) {
      return employeeRepository.findById(id);
   }

   public void updateEmployee(Employee e) {
      Employee existing = employeeRepository.findById(e.getId())
         .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + e.getId()));
      existing.setName(e.getName());
      existing.setEmail(e.getEmail());
      existing.setRole(normalizeRole(e.getRole()));
      if (e.getPassword() != null && !e.getPassword().isBlank()) {
         existing.setPassword(passwordEncoder.encode(e.getPassword()));
      }
      employeeRepository.save(existing);
   }

   @Override
   public Optional<Employee> findById(Integer id) {
      return employeeRepository.findById(id);
   }

   @Override
   public void dropEmployee(Integer id) {
      employeeRepository.deleteById(id);
   }

   private String normalizeRole(String role) {
      if (role == null || role.isBlank()) {
         return "Member";
      }
      String normalized = role.trim().replace("-", "_").replace("ROLE_", "").toUpperCase();
      return switch (normalized) {
         case "ADMIN" -> "Admin";
         case "MANAGER" -> "Manager";
         default -> "Member";
      };
   }
}
