package com.example.sample_security.model;

public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private boolean enabled;
    private Collection<Role> roles;

    // Constructors, getters, setters
    public User() {}

    public User(Long id, String username, String password, String email, boolean enabled) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.enabled = enabled;
    }

    // Getters and setters...
}