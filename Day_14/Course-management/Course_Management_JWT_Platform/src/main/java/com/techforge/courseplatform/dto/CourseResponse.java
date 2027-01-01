package com.techforge.courseplatform.dto;

import com.techforge.courseplatform.entity.Course;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CourseResponse(Long id, String title, String description, String category,
                             Integer durationHours, BigDecimal price, boolean published,
                             LocalDateTime createdAt, LocalDateTime updatedAt) {
    public static CourseResponse from(Course c) {
        return new CourseResponse(c.getId(), c.getTitle(), c.getDescription(), c.getCategory(),
            c.getDurationHours(), c.getPrice(), c.isPublished(), c.getCreatedAt(), c.getUpdatedAt());
    }
}
