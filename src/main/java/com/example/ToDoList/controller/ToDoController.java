package com.example.ToDoList.controller;

import com.example.ToDoList.entity.ToDo;
import com.example.ToDoList.request.TodoRequest;
import com.example.ToDoList.response.TodoResponse;
import com.example.ToDoList.service.ToDoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class ToDoController {
    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public TodoResponse createTodo(@Valid @RequestBody TodoRequest todoRequest)
    {
        return toDoService.createTodo(todoRequest);
    }
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<TodoResponse> getAlltodos()
    {
        return toDoService.getAllTodos();
    }
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}")
    public TodoResponse todoCompletion(@PathVariable @Min(1) int id)
    {
        return toDoService.todocompletion(id);
    }
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/{id}")
    public void deleteToDo(@PathVariable @Min(1) int id)
    {
        toDoService.deleteToDo(id);
    }
}
