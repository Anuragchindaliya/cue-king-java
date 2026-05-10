package com.cue_king.cueking.auth.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String role; // PLAYER or CLUB_OWNER
}