package com.cue_king.cueking.auth.dto;

import lombok.*;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String role;
}
