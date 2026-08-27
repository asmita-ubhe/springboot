package com.example.ToDoList.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotEmpty(message = "first name is mandatory")
    @Size(min = 1,max = 20, message = "firstname contains atleast 1 character")
    private String firstname;

    @NotEmpty(message = "Lastname  is mandatory")
    @Size(min = 1,max = 20, message = "Lastname contains atleast 1 character")
    private String lastname;

    @NotEmpty(message = "email  is mandatory")
    @Email(message = "Email format is incorrect")
    private String email;

    @NotEmpty(message = "password is mandatory")
    @Size(min = 5,max = 20, message = "password contains atleast 5 character")
    private String passwoord;

    public RegisterRequest(String firstname, String lastname, String email, String passwoord) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.passwoord = passwoord;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswoord() {
        return passwoord;
    }

    public void setPasswoord(String passwoord) {
        this.passwoord = passwoord;
    }
}
