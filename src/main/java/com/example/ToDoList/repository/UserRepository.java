package com.example.ToDoList.repository;

import com.example.ToDoList.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends CrudRepository<User, Integer> {

    Optional<User> findByEmail(String Email);
    @Query("Select count(u) from User u JOIN u.authorities a WHERE a.authority = 'ROLE_ADMIN'")
    int countAlladmins();
}
