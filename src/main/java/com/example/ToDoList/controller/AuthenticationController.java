package com.example.ToDoList.controller;

import com.example.ToDoList.request.AuthenticationRequest;
import com.example.ToDoList.request.RegisterRequest;
import com.example.ToDoList.response.AuthenticationResponse;
import com.example.ToDoList.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication REST api endpoints", description = "Operation related to register & login")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @Operation(summary = "Register a user", description = "create new user in db")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest registerRequest) throws Exception{
        authenticationService.register(registerRequest);
    }
    @Operation(summary = "LOGIN a user", description = "LOGIN A user in db")
    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/login")
    public AuthenticationResponse login(@Valid @RequestBody AuthenticationRequest authRequest)
    {
        return authenticationService.login(authRequest);
    }

}
