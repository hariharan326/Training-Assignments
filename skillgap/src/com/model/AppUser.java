package com.model;

public class AppUser {

    private int id;
    private String fullName;
    private String email;
    private String role;

    public AppUser(int id, String fullName, String email, String role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "AppUser{id=" + id + ", fullName='" + fullName + "', email='" + email + "', role='" + role + "'}";
    }
}