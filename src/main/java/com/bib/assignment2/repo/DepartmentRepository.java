package com.bib.assignment2.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bib.assignment2.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}
