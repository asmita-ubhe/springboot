package com.example.ToDoList.service;

import com.example.ToDoList.entity.ToDo;
import com.example.ToDoList.entity.User;
import com.example.ToDoList.repository.ToDoRepository;
import com.example.ToDoList.request.TodoRequest;
import com.example.ToDoList.response.TodoResponse;
import com.example.ToDoList.util.FindAuthenticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ToDoServiceImpl implements ToDoService{

    private final ToDoRepository toDoRepository;
    private final FindAuthenticatedUser findAuthenticatedUser;

    public ToDoServiceImpl(ToDoRepository toDoRepository, FindAuthenticatedUser findAuthenticatedUser) {
        this.toDoRepository = toDoRepository;
        this.findAuthenticatedUser = findAuthenticatedUser;
    }

    @Override
    @Transactional
    public TodoResponse createTodo(TodoRequest todoRequest) {
        User currentUser= findAuthenticatedUser.getAuthenticatedUser();

        ToDo toDo=new ToDo(
                todoRequest.getTitle(),
                todoRequest.getDescription(),
                todoRequest.getPriority(),
                false,
                currentUser
        );
        ToDo savedToDo = toDoRepository.save(toDo);

        return convertintoTodoResponse(savedToDo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TodoResponse> getAllTodos() {
        User currentUser = findAuthenticatedUser.getAuthenticatedUser();
        return  toDoRepository.findByOwner(currentUser)
                .stream()
                .map(this::convertintoTodoResponse)
                .toList();
    }

    @Override
    @Transactional
    public TodoResponse todocompletion(int id) {
        User currentUser = findAuthenticatedUser.getAuthenticatedUser();
        Optional<ToDo> toDo= toDoRepository.findByIdAndOwner(id,currentUser);

        if(toDo.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found");
        }
        toDo.get().setComplete(!toDo.get().isComplete());//is complete is false now. It will set true
        ToDo updatedTodo= toDoRepository.save(toDo.get());
        return convertintoTodoResponse(updatedTodo);
    }

    @Override
    public void deleteToDo(int id) {
        User currentUser = findAuthenticatedUser.getAuthenticatedUser();
        Optional<ToDo> toDo= toDoRepository.findByIdAndOwner(id,currentUser);

        if(toDo.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found");
        }
        toDoRepository.delete(toDo.get());
    }

    public TodoResponse convertintoTodoResponse(ToDo toDo)
    {
        TodoResponse todoResponse=new TodoResponse(
                toDo.getId(),
                toDo.getTitle(),
                toDo.getDescription(),
                toDo.getPriority(),
                toDo.isComplete()
        );
        return  todoResponse;
    }
}
