package com.firstProject.web.Models;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

public class User {
    public User(String username, boolean isLocked, Integer failedAttempts,String role ,String email, String id, String password, LocalDate dateOfBirth, boolean acceptedTerms) {
        this.username = username;
        this.isLocked = isLocked;
        this.failedAttempts = failedAttempts;
        this.email = email;
        this.id = id;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.acceptedTerms = acceptedTerms;
        this.role = role;
    }
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username must be 3 to 30 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Only letters, numbers and underscores")
    private String username;
    private String role = "CUSTOMER";

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    private boolean isLocked;

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    public Integer getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(Integer failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    private Integer failedAttempts;



    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;

    public User() {

    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String setId(String id) {
        this.id = id;
        return id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public boolean isAcceptedTerms() {
        return acceptedTerms;
    }

    public void setAcceptedTerms(boolean acceptedTerms) {
        this.acceptedTerms = acceptedTerms;
    }

    @Id
    private String id;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be 8 to 64 characters")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).+$",
            message = "Password needs an uppercase letter, a lowercase letter and a number"
    )
    private String password;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @AssertTrue(message = "You must accept the terms")
    private boolean acceptedTerms;
}
