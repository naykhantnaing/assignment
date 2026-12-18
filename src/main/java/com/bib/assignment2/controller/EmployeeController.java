package com.bib.assignment2.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bib.assignment2.dto.EmployeeViewDto;
import com.bib.assignment2.model.Employee;
import com.bib.assignment2.service.EmployeeService;
import org.springframework.web.bind.annotation.PostMapping;


@RequestMapping("/employee")
@Controller
public class EmployeeController {
    
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("")
    public String EmployeePage(Model model) {
        List<EmployeeViewDto> employees = employeeService.allEmployee();
        model.addAttribute("employees", employees);
        return "admin/employee/employees";
    }

    @GetMapping("/add")
    public String EmployeeAddingPage(Model model) {
        model.addAttribute("employee", new Employee());
        return "admin/employee/employee-add";
    }

    @PostMapping("/add")
    public String EmployeeAdd(@ModelAttribute("employee") Employee employee, Model model) {
        employeeService.addEmployee(employee);
        return "redirect:/employee";
    }

    @GetMapping("/{id}/edit")
    public String EmployeeEditPage(@org.springframework.web.bind.annotation.PathVariable Integer id, Model model) {
        Employee employee = employeeService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
        employee.setPassword(null);
        model.addAttribute("employee", employee);
        return "admin/employee/employee-edit";
    }

    @PostMapping("/{id}/edit")
    public String EmployeeUpdate(@org.springframework.web.bind.annotation.PathVariable Integer id,
                                 @ModelAttribute("employee") Employee employee) {
        employee.setId(id);
        employeeService.updateEmployee(employee);
        return "redirect:/employee";
    }

    @PostMapping("/{id}/delete")
    public String EmployeeDelete(@org.springframework.web.bind.annotation.PathVariable Integer id) {
        employeeService.dropEmployee(id);
        return "redirect:/employee";
    }
    
}
