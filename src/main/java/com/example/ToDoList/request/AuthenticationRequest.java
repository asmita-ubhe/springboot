package com.example.ToDoList.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class AuthenticationRequest {
    @NotEmpty(message = "email  is mandatory")
    @Email(message = "Email format is incorrect")
    private String email;

    @NotEmpty(message = "password is mandatory")
    @Size(min = 5,max = 20, message = "password contains atleast 5 character")
    private String passwoord;

    public String getEmail() {
        return email;
    }

    public String getPasswoord() {
        return passwoord;
    }
}
