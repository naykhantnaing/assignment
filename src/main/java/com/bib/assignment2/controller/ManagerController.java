package com.bib.assignment2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bib.assignment2.service.DepartmentService;
import com.bib.assignment2.service.EmployeeService;

@Controller
@RequestMapping("/manager")
public class ManagerController {
    
    private final EmployeeService employeeService;
    private final DepartmentService departmentService;
    

    public ManagerController(EmployeeService employeeService, DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    @GetMapping("")
    public String DepartmentPage(Model model) {
        model.addAttribute("departments", departmentService.allDepartment());
        model.addAttribute("employeeWithDept", employeeService.allEmployee());
        return "manager/dashboard";
    }
}
