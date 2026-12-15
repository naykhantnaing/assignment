package com.assignment.Assignment1.service;

import java.util.List;
import java.util.Optional;

import com.assignment.Assignment1.model.Student;

public interface StudentService {
   List<Student> getAllStudents();

   void addStudent(Student student);

   Optional<Student> getStudentById(int studentId);

   int updateStudent(Student student);

   int dropStudent(int studentId);
}
