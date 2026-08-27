package com.example.ToDoList.service;

import com.example.ToDoList.request.AuthenticationRequest;
import com.example.ToDoList.request.RegisterRequest;
import com.example.ToDoList.response.AuthenticationResponse;
import org.springframework.stereotype.Service;


public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;
    AuthenticationResponse login(AuthenticationRequest authenticationRequest);
}
