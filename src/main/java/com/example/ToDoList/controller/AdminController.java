package com.example.ToDoList.controller;

import com.example.ToDoList.entity.User;
import com.example.ToDoList.response.UserResponse;
import com.example.ToDoList.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<UserResponse> getAllUsers()
    {
        return adminService.getAllUsers();
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}")
    public UserResponse promotoAdmins(@PathVariable int id)
    {
        return adminService.promotetoAdmin(id);
    }

    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/{id}")
    public void deleteNonAdmins(@PathVariable int id)
    {
        adminService.deleteNonAdminUser(id);
    }
}
