package com.techforge.courseplatform.service;

import com.techforge.courseplatform.dto.ApiMessage;
import com.techforge.courseplatform.entity.*;
import com.techforge.courseplatform.exception.ApiException;
import com.techforge.courseplatform.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollments;
    private final UserRepository users;
    private final CourseRepository courses;
    public EnrollmentService(EnrollmentRepository e, UserRepository u, CourseRepository c) {
        this.enrollments=e; this.users=u; this.courses=c;
    }
    @Transactional
    public ApiMessage enroll(String email, Long courseId) {
        User user = users.findByEmailIgnoreCase(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"User not found."));
        Course course = courses.findById(courseId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Course not found."));
        if (!course.isPublished()) throw new ApiException(HttpStatus.BAD_REQUEST,"This course is not open for enrollment.");
        if (enrollments.existsByUserIdAndCourseId(user.getId(), courseId))
            throw new ApiException(HttpStatus.CONFLICT,"You are already enrolled in this course.");
        Enrollment e = new Enrollment(); e.setUser(user); e.setCourse(course); enrollments.save(e);
        return new ApiMessage("You have successfully enrolled in " + course.getTitle() + ".");
    }
    @Transactional(readOnly = true)
    public List<Map<String,Object>> myEnrollments(String email) {
        User user = users.findByEmailIgnoreCase(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"User not found."));
        return enrollments.findByUserIdOrderByEnrolledAtDesc(user.getId()).stream().map(e -> Map.<String,Object>of(
            "enrollmentId", e.getId(), "courseId", e.getCourse().getId(), "courseTitle", e.getCourse().getTitle(),
            "status", e.getStatus(), "enrolledAt", e.getEnrolledAt())).toList();
    }
}
