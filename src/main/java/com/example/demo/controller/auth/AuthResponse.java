package com.example.demo.controller.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String type;
    
    public AuthResponse(String token) {
        this.token = token;
        this.type = "Bearer";
    }
}
