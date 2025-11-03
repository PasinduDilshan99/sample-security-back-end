package com.example.sample_security.dto;

public class LoginRequest {
    private String username;
    private String password;

    // Constructors, getters, setters
    public LoginRequest() {}

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters and setters...
}