package com.techforge.studentapi.service;

import com.techforge.studentapi.dto.StudentRequest;
import com.techforge.studentapi.model.Student;
import com.techforge.studentapi.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAll(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }
        return repository
                .findByFullNameContainingIgnoreCaseOrCourseContainingIgnoreCase(
                        keyword.trim(), keyword.trim());
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with id: " + id));
    }

    public Student create(StudentRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A student with this email already exists");
        }
        Student student = new Student(
                request.fullName().trim(),
                request.email().trim().toLowerCase(),
                request.age(),
                request.course().trim());
        return repository.save(student);
    }

    public Student update(Long id, StudentRequest request) {
        Student student = getById(id);

        if (repository.existsByEmailAndStudentIdNot(request.email(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Another student already uses this email");
        }

        student.setFullName(request.fullName().trim());
        student.setEmail(request.email().trim().toLowerCase());
        student.setAge(request.age());
        student.setCourse(request.course().trim());
        return repository.save(student);
    }

    public void delete(Long id) {
        Student student = getById(id);
        repository.delete(student);
    }
}
