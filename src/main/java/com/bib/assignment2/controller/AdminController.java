package com.bib.assignment2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bib.assignment2.service.EmployeeService;

@Controller
@RequestMapping("/admin")
public class AdminController {


    private final EmployeeService employeeService;

    public AdminController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("")
    public String AdminDashboard(Model model) {
        model.addAttribute("manager_role", employeeService.findEmployeeWithManagerRole());
        model.addAttribute("member_role", employeeService.findEmployeeWithMemberRole());
        return "admin/dashboard";
    }

}
