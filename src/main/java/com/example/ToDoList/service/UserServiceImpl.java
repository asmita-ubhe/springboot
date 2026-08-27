package com.example.ToDoList.service;

import com.example.ToDoList.config.SecurityConfig;
import com.example.ToDoList.entity.Authority;
import com.example.ToDoList.entity.User;
import com.example.ToDoList.repository.UserRepository;
import com.example.ToDoList.request.UpdatePasswordRequest;
import com.example.ToDoList.response.UserResponse;
import com.example.ToDoList.util.FindAuthenticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final FindAuthenticatedUser findAuthenticatedUser;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, FindAuthenticatedUser findAuthenticatedUser, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.findAuthenticatedUser = findAuthenticatedUser;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserInfo() {
       User user = findAuthenticatedUser.getAuthenticatedUser();
        return new UserResponse(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                user.getAuthorities().stream().map(auth -> (Authority)auth).toList());

    }

    @Override
    public void deleteuser() {
        User user = findAuthenticatedUser.getAuthenticatedUser();
        if(isLastadmin(user))
        {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"admin cannnot delete itself");
        }
        userRepository.delete(user);
    }

    @Override
    @Transactional
    public void updatePassword(UpdatePasswordRequest updatePasswordRequest) {
        User user = findAuthenticatedUser.getAuthenticatedUser();
        System.out.println(user.getPassword());
        System.out.println(updatePasswordRequest.getOldpasswoord());
        if(!isOldPasswordCorrect(user.getPassword(),updatePasswordRequest.getOldpasswoord()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"current password is incorrect");
        }

        if(!confirmPasswordMatched(updatePasswordRequest.getNewpasswoord(),updatePasswordRequest.getNewpasswoord()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"new password not matched");
        }
        if(!isNewPasswordDifferent(updatePasswordRequest.getOldpasswoord(),updatePasswordRequest.getNewpasswoord()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"old password and new pasword must be different");
        }
        user.setPassword(passwordEncoder.encode(updatePasswordRequest.getNewpasswoord()));
        userRepository.save(user);

    }

    private boolean isOldPasswordCorrect(String currentPassword, String oldPasssword)
    {
        return passwordEncoder.matches(oldPasssword, currentPassword);
    }

    private boolean confirmPasswordMatched(String newPwd, String ConfirmPwd)
    {
        return newPwd.equals(ConfirmPwd);
    }
    private boolean isNewPasswordDifferent(String oldPwd, String newPwd)
    {
        return !oldPwd.equals(newPwd);
    }

    private boolean isLastadmin(User user)
    {
        boolean isAdmin = user.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));
        if(isAdmin)
        {
            int adminCount= userRepository.countAlladmins();
            return adminCount<=1;
        }
        return false;
    }
}
