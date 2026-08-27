package com.example.ToDoList.service;

import com.example.ToDoList.response.UserResponse;

import java.util.List;

public interface AdminService {

    List<UserResponse> getAllUsers();

    UserResponse promotetoAdmin(int id);

    void deleteNonAdminUser(int id);
}
