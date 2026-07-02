package com.defenceprep.defenceprep_backend.auth.controller;

import com.defenceprep.defenceprep_backend.auth.dto.RegisterRequest;
import com.defenceprep.defenceprep_backend.auth.dto.LoginRequest;
import com.defenceprep.defenceprep_backend.auth.service.AuthService;
import com.defenceprep.defenceprep_backend.common.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(
            @Valid @RequestBody RegisterRequest request) {

        String message = authService.register(request);

        ApiResponse<Void> response =
                new ApiResponse<>(true, message, null);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(
            @Valid @RequestBody LoginRequest request) {

        String token = authService.login(request);

        ApiResponse<String> response =
                new ApiResponse<>(true, "Login successful", token);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<String>> profile(Authentication authentication) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Profile fetched successfully",
                        authentication.getName()
                )
        );
    }
}