package com.assignment.Assignment1.controller;

import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.assignment.Assignment1.model.Student;
import com.assignment.Assignment1.service.StudentService;

@RequestMapping({"/student"})
@Controller
public class StudentController {
   private final StudentService studentService;

   public StudentController(StudentService studentService) {
      this.studentService = studentService;
   }

   @GetMapping({""})
   public String studentPage(Model model) {
      model.addAttribute("students", this.studentService.getAllStudents());
      return "student/students";
   }

   @GetMapping({"/add"})
   public String studentAddPage(Model model) {
      model.addAttribute("student", new Student());
      model.addAttribute("formAction", "/student/add");
      model.addAttribute("formTitle", "Add Student");
      return "student/student-form";
   }

   @PostMapping({"/add"})
   public String addStudent(@ModelAttribute Student student, Model model, RedirectAttributes rd) {
      if (this.validate(student) == null) {
         this.studentService.addStudent(student);
         rd.addFlashAttribute("message", "Student Adding Successful");
         return "redirect:/student";
      } else {
         model.addAttribute("student", new Student());
         model.addAttribute("formAction", "/student/add");
         model.addAttribute("formTitle", "Add Student");
         model.addAttribute("error", this.validate(student));
         return "student/student-form";
      }
   }

   @GetMapping({"/edit/{id}"})
   public String studentEditPage(@PathVariable Integer id, Model model) {
      Optional<Student> student = this.studentService.getStudentById(id);
      model.addAttribute("student", student);
      model.addAttribute("formAction", "/student/edit/" + String.valueOf(id));
      model.addAttribute("formTitle", "Edit Student");
      return "student/student-form";
   }

   @PostMapping({"/edit/{id}"})
   public String editStudent(@ModelAttribute Student student, @PathVariable Integer id, Model model, RedirectAttributes rd) {
      if (this.validate(student) == null) {
         this.studentService.updateStudent(student);
         rd.addFlashAttribute("message", "Student Editing Successful");
         return "redirect:/student";
      } else {
         Optional<Student> s = this.studentService.getStudentById(id);
         model.addAttribute("student", s);
         model.addAttribute("formAction", "/student/edit/" + String.valueOf(id));
         model.addAttribute("formTitle", "Edit Student");
         return "student/student-form";
      }
   }

   @GetMapping({"/drop/{id}"})
   public String dropStudent(@PathVariable Integer id, Model model, RedirectAttributes rd) {
      if (this.studentService.dropStudent(id) > 0) {
         rd.addFlashAttribute("message", "Student deleting success");
         return "redirect:/student";
      } else {
         model.addAttribute("error", " Student not found");
         return "student/students";
      }
   }

   private String validate(Student student) {
      return !this.isBlank(student.getName()) && !this.isBlank(student.getEmail()) && !this.isBlank(student.getGender()) && student.getAge() > 0 ? null : "Please Fill in name, email, age and gender";
   }

   private boolean isBlank(String value) {
      return value == null || value.isBlank();
   }
}
