package com.cue_king.cueking.auth.service;


import com.cue_king.cueking.auth.dto.RegisterRequest;
import com.cue_king.cueking.auth.dto.UserResponse;
import com.cue_king.cueking.auth.entity.Role;
import com.cue_king.cueking.auth.entity.UserEntity;
import com.cue_king.cueking.auth.entity.repository.UserRepository;
import com.cue_king.cueking.auth.util.JwtUtil;
import com.cue_king.cueking.common.exception.CustomException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(RegisterRequest request) {

        // check duplicate email
        userRepository.findByEmail(request.getEmail())
                .ifPresent(user -> {
                    throw new CustomException("AUTH_001", "Email already exists");
                });

        // convert role
        Role role;
        try {
            role = Role.valueOf(request.getRole().toUpperCase());
        } catch (Exception e) {
            throw new CustomException("AUTH_002", "Invalid role");
        }

        // create user
        UserEntity user = UserEntity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword())) // 🔐 encrypted
                .role(role)
                .build();

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }

    private final JwtUtil jwtUtil;

    public String login(String username, String password) {

        // Dummy validation (replace later with DB)
        if ("admin".equals(username) && "admin123".equals(password)) {
            return jwtUtil.generateToken(username);
        }

        throw new RuntimeException("Invalid credentials");
    }
}
