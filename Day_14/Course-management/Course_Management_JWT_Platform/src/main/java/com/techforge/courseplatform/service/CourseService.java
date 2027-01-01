package com.techforge.courseplatform.service;

import com.techforge.courseplatform.dto.*;
import com.techforge.courseplatform.entity.Course;
import com.techforge.courseplatform.exception.ApiException;
import com.techforge.courseplatform.repository.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CourseService {
    private final CourseRepository courses;
    public CourseService(CourseRepository courses) { this.courses = courses; }
    @Transactional(readOnly = true)
    public List<CourseResponse> getAll(String category) {
        List<Course> result = (category == null || category.isBlank())
            ? courses.findAll() : courses.findByCategoryIgnoreCaseAndPublishedTrue(category.trim());
        return result.stream().filter(c -> c.isPublished()).map(CourseResponse::from).toList();
    }
    @Transactional(readOnly = true)
    public CourseResponse getById(Long id) {
        Course course = find(id);
        if (!course.isPublished()) throw new ApiException(HttpStatus.NOT_FOUND, "Course with ID " + id + " was not found.");
        return CourseResponse.from(course);
    }
    public CourseResponse create(CourseRequest request) {
        Course c = new Course(); apply(c, request); return CourseResponse.from(courses.save(c));
    }
    public CourseResponse update(Long id, CourseRequest request) {
        Course c = find(id); apply(c, request); return CourseResponse.from(courses.save(c));
    }
    public void delete(Long id) { courses.delete(find(id)); }
    private Course find(Long id) {
        return courses.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Course with ID " + id + " was not found."));
    }
    private void apply(Course c, CourseRequest r) {
        c.setTitle(r.title().trim()); c.setDescription(r.description().trim()); c.setCategory(r.category().trim());
        c.setDurationHours(r.durationHours()); c.setPrice(r.price()); c.setPublished(r.published() == null || r.published());
    }
}
