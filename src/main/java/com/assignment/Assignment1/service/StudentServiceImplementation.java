package com.assignment.Assignment1.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.assignment.Assignment1.model.Student;
import com.assignment.Assignment1.repo.StudentRepository;

@Service
public class StudentServiceImplementation implements StudentService {
   private final StudentRepository studentRepository;

   public StudentServiceImplementation(StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }

   public List<Student> getAllStudents() {
      return this.studentRepository.getAllStudents();
   }

   public void addStudent(Student student) {
      this.studentRepository.addStudent(student);
   }

   public Optional<Student> getStudentById(int studentId) {
      return this.studentRepository.findById(studentId);
   }

   public int updateStudent(Student student) {
      return this.studentRepository.updateStudent(student);
   }

   public int dropStudent(int studentId) {
      return this.studentRepository.dropStudent(studentId);
   }
}
