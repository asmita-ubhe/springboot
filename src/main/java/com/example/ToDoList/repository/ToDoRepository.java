package com.example.ToDoList.repository;

import com.example.ToDoList.entity.ToDo;
import com.example.ToDoList.entity.User;
import com.example.ToDoList.response.TodoResponse;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ToDoRepository extends CrudRepository<ToDo, Integer> {
List<ToDo> findByOwner(User owner);
Optional<ToDo> findByIdAndOwner(int id, User owner);
}
