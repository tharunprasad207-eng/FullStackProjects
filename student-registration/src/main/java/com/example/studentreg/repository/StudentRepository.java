package com.example.studentreg.repository;

import com.example.studentreg.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // SELECT operations - Spring Data JPA provides these automatically!
    List<Student> findByDepartment(String department);
    Student findByEmail(String email);
}