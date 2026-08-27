package com.example.ToDoList.controller;

import com.example.ToDoList.entity.User;
import com.example.ToDoList.request.UpdatePasswordRequest;
import com.example.ToDoList.response.UserResponse;
import com.example.ToDoList.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/info")
    public UserResponse getinfo()
    {
        return userService.getUserInfo();
    }
    @DeleteMapping
    void deleteUser()
    {
        userService.deleteuser();
    }
    @PutMapping("/updatePassword")
    void updatePassword(@Valid @RequestBody UpdatePasswordRequest updatePasswordRequest) throws Exception
    {
        userService.updatePassword(updatePasswordRequest);
    }
}
