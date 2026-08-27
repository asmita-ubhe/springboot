package com.example.ToDoList.service;

import com.example.ToDoList.entity.User;
import com.example.ToDoList.request.UpdatePasswordRequest;
import com.example.ToDoList.response.UserResponse;

public interface UserService {

     UserResponse getUserInfo();
     void deleteuser();

     void updatePassword(UpdatePasswordRequest updatePasswordRequest);
}
