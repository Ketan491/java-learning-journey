package com.techforge.courseplatform.service;

import com.techforge.courseplatform.dto.*;
import com.techforge.courseplatform.entity.*;
import com.techforge.courseplatform.exception.ApiException;
import com.techforge.courseplatform.repository.UserRepository;
import com.techforge.courseplatform.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthService(UserRepository users, PasswordEncoder encoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.users = users; this.encoder = encoder; this.authenticationManager = authenticationManager; this.jwtService = jwtService;
    }
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email))
            throw new ApiException(HttpStatus.CONFLICT, "An account with this email already exists. Please log in.");
        User user = new User();
        user.setFullName(request.fullName().trim()); user.setEmail(email);
        user.setPassword(encoder.encode(request.password())); user.setRole(Role.STUDENT);
        users.save(user);
        return response("Registration successful. Welcome to the course platform!", user);
    }
    public AuthResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();
        try { authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, request.password())); }
        catch (BadCredentialsException ex) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Incorrect email or password. Please try again.");
        } catch (DisabledException ex) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Your account is disabled. Contact the administrator.");
        }
        User user = users.findByEmailIgnoreCase(email)
            .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Incorrect email or password."));
        if (!user.isEnabled()) throw new ApiException(HttpStatus.FORBIDDEN, "Your account is disabled. Contact the administrator.");
        return response("Login successful. You are now authenticated.", user);
    }
    private AuthResponse response(String message, User user) {
        return new AuthResponse(message, "Bearer", jwtService.generateToken(user),
            jwtService.getExpirationSeconds(), UserResponse.from(user));
    }
    public UserResponse me(String email) {
        User user = users.findByEmailIgnoreCase(email)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User account was not found."));
        return UserResponse.from(user);
    }
}
