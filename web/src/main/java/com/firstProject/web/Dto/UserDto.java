package com.firstProject.web.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;

public class UserDto {
    private String username;
    private String role;
    @Id
    private String id;

    public void setId(String id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public UserDto() {

    }

    public String getUsername() {
        return username;
    }

    public UserDto(String username, String email,String role) {
        this.username = username;
        this.email = email;
        this.role = role;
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

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;;

    public String getId() {
        return id;
    }

}
