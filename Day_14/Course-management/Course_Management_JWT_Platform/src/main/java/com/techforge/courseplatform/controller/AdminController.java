package com.techforge.courseplatform.controller;

import com.techforge.courseplatform.dto.ApiMessage;
import com.techforge.courseplatform.entity.*;
import com.techforge.courseplatform.exception.ApiException;
import com.techforge.courseplatform.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final UserRepository users;
    public AdminController(UserRepository users) { this.users=users; }
    @PatchMapping("/users/{id}/disable")
    public ApiMessage disableUser(@PathVariable Long id) {
        User u=users.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"User not found."));
        u.setEnabled(false); users.save(u); return new ApiMessage("User account disabled.");
    }
    @PatchMapping("/users/{id}/enable")
    public ApiMessage enableUser(@PathVariable Long id) {
        User u=users.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"User not found."));
        u.setEnabled(true); users.save(u); return new ApiMessage("User account enabled.");
    }
}
