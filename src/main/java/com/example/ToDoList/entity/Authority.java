package com.example.ToDoList.entity;

import jakarta.persistence.Embeddable;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
@Embeddable
public class Authority implements GrantedAuthority {

    private String authority;

    public Authority(String authority)
    {
        this.authority=authority;
    }

    public Authority() {

    }

    @Override
    public  String getAuthority() {
        return authority;
    }
}
