package com.bib.assignment2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bib.assignment2.model.Department;
import com.bib.assignment2.repo.DepartmentRepository;

@Service
public class DepartmentServiceImplementation implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    
    public DepartmentServiceImplementation(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> allDepartment(){
        return departmentRepository.findAll();
    }

}
