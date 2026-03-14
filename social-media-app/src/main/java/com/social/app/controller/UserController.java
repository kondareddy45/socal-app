package com.social.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.social.app.model.User;
import com.social.app.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    // Create user
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return repository.save(user);
    }

    // Get all users
    @GetMapping
    public List<User> getUsers() {
        return repository.findAll();
    }
}
