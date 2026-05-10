package com.cue_king.cueking.auth.controller;

import com.cue_king.cueking.auth.dto.LoginRequest;
import com.cue_king.cueking.auth.dto.LoginResponse;
import com.cue_king.cueking.auth.dto.RegisterRequest;
import com.cue_king.cueking.auth.dto.UserResponse;
import com.cue_king.cueking.auth.service.AuthService;
import com.cue_king.cueking.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request) {

        String token = authService.login(request.getUsername(), request.getPassword());

        return ApiResponse.<LoginResponse>builder()
                .success(true)
                .data(new LoginResponse(token))
                .message("Login successful")
                .build();
    }
    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@RequestBody RegisterRequest request) {

        return ApiResponse.<UserResponse>builder()
                .success(true)
                .data(authService.register(request))
                .message("User registered successfully")
                .build();
    }
}