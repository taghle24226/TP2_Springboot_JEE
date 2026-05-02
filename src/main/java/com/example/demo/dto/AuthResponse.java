package com.example.demo.dto;

import com.example.demo.entity.AppUser;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
public class AuthResponse {
    private String token;
    private AppUser user;
}