package com.example.ToDoList.service;

import com.example.ToDoList.entity.Authority;
import com.example.ToDoList.entity.User;
import com.example.ToDoList.repository.UserRepository;
import com.example.ToDoList.request.AuthenticationRequest;
import com.example.ToDoList.request.RegisterRequest;
import com.example.ToDoList.response.AuthenticationResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional
    public void register(RegisterRequest input) throws Exception {
        if(isEmailtaken(input.getEmail()))
        {
            throw new Exception("Email is already taken");
        }
        User user=buildNewUser(input);
        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthenticationResponse login(AuthenticationRequest authenticationRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(),authenticationRequest.getPasswoord())
        );
        User user=userRepository.findByEmail(authenticationRequest.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        String jwttoken= jwtService.generatetoken(new HashMap<>(),user);

        return new AuthenticationResponse(jwttoken);
    }

    private User buildNewUser(RegisterRequest input)
    {
        User user=new User();
        user.setId(0);
        user.setFirstname(input.getFirstname());
        user.setLastname(input.getLastname());
        user.setEmail(input.getEmail());
        user.setPassword(passwordEncoder.encode(input.getPasswoord()));
        user.setAuthorities(initialAuthority());
        return user;
    }
    private boolean isEmailtaken(String email)
    {
        return userRepository.findByEmail(email).isPresent();
    }

    private List<Authority> initialAuthority()
    {
        boolean isFirstUser = userRepository.count()==0;
        List<Authority> authorities=new ArrayList<>();
        authorities.add(new Authority("ROLE_EMPLOYEE"));
        if(isFirstUser)
        {
            authorities.add(new Authority("ROLE_ADMIN"));

        }
        return authorities;
    }
}
