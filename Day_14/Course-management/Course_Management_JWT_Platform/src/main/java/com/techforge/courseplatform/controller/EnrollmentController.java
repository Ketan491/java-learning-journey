package com.techforge.courseplatform.controller;

import com.techforge.courseplatform.dto.ApiMessage;
import com.techforge.courseplatform.service.EnrollmentService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService service;
    public EnrollmentController(EnrollmentService service) { this.service=service; }
    @PostMapping("/courses/{courseId}") public ApiMessage enroll(@PathVariable Long courseId, Authentication auth) {
        return service.enroll(auth.getName(), courseId);
    }
    @GetMapping("/me") public List<Map<String,Object>> mine(Authentication auth) { return service.myEnrollments(auth.getName()); }
}
