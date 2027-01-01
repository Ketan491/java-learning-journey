package com.techforge.courseplatform.repository;

import com.techforge.courseplatform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByPublishedTrueOrderByTitleAsc();
    List<Course> findByCategoryIgnoreCaseAndPublishedTrue(String category);
}
