package com.example.ToDoList.service;

import com.example.ToDoList.entity.ToDo;
import com.example.ToDoList.request.TodoRequest;
import com.example.ToDoList.response.TodoResponse;

import java.util.List;
import java.util.Optional;

public interface ToDoService {

    TodoResponse createTodo(TodoRequest todoRequest);

    List<TodoResponse> getAllTodos();
    TodoResponse todocompletion(int id);
    void deleteToDo(int id);
}
