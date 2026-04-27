package com.demo.app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class AuthDto {

    @Data
    public static class LoginRequest {
        @NotBlank
        private String username;

        @NotBlank
        private String password;
    }

    @Data
    public static class RegisterRequest {
        @NotBlank
        @Size(min = 3, max = 50)
        private String username;

        @NotBlank
        @Email
        private String email;

        @NotBlank
        @Size(min = 6)
        private String password;
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String username;
        private java.util.Set<String> roles;

        public AuthResponse(String token, String username, java.util.Set<String> roles) {
            this.token = token;
            this.username = username;
            this.roles = roles;
        }
    }
}
