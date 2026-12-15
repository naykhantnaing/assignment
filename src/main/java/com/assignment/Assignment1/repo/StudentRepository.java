package com.assignment.Assignment1.repo;

import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.assignment.Assignment1.model.Student;

@Repository
public class StudentRepository {
   private static final RowMapper<Student> STUDENT_MAPPER = (rs, rowNum) -> {
      Student s = new Student();
      s.setId(rs.getInt("id"));
      s.setName(rs.getString("name"));
      s.setEmail(rs.getString("email"));
      s.setAge(rs.getInt("age"));
      s.setGender(rs.getString("gender"));
      return s;
   };
   private final JdbcTemplate jdt;

   public StudentRepository(JdbcTemplate jdt) {
      this.jdt = jdt;
   }

   public void addStudent(Student student) {
      String sql = "INSERT INTO student(name,email,age,gender) VALUES(?,?,?,?)";
      this.jdt.update(sql, new Object[]{student.getName(), student.getEmail(), student.getAge(), student.getGender()});
   }

   public List<Student> getAllStudents() {
      String sql = "SELECT * FROM student";
      return this.jdt.query(sql, STUDENT_MAPPER);
   }

   public Optional<Student> findById(int studentId) {
      String sql = "SELECT * FROM student WHERE id = ?";
      List<Student> students = this.jdt.query(sql, STUDENT_MAPPER, new Object[]{studentId});
      return students.isEmpty() ? Optional.empty() : Optional.of((Student)students.get(0));
   }

   public int updateStudent(Student student) {
      String sql = "UPDATE student SET name=?, email=?, age=?, gender=? WHERE id=?";
      return this.jdt.update(sql, new Object[]{student.getName(), student.getEmail(), student.getAge(), student.getGender(), student.getId()});
   }

   public int dropStudent(int studentId) {
      String sql = "DELETE FROM student WHERE id = ?";
      return this.jdt.update(sql, new Object[]{studentId});
   }
}
