package com.techforge.studentapi.repository;

import com.techforge.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndStudentIdNot(String email, Long studentId);
    List<Student> findByFullNameContainingIgnoreCaseOrCourseContainingIgnoreCase(
            String fullName, String course);
}
