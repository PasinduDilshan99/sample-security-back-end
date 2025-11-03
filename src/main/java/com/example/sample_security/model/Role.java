package com.example.sample_security.model;

public class Role {
    private Long id;
    private String name;
    private Collection<Privilege> privileges;

    // Constructors, getters, setters
    public Role() {}

    public Role(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
