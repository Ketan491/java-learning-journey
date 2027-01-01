package com.techforge.courseplatform.dto;

public record AuthResponse(String message, String tokenType, String accessToken, long expiresInSeconds,
                           UserResponse user) {}
