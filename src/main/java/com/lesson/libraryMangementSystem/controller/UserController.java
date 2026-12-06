package com.lesson.libraryMangementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lesson.libraryMangementSystem.Entity.User;
import java.util.*;
import com.lesson.libraryMangementSystem.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/users")
    public void createUser(@RequestBody User user) {
        userService.saveUser(user);
    }

    @PutMapping("/users/{username}")
    public void updateUser(@PathVariable String username, @RequestBody User user) {
        User useinddb = userService.findByUsername(username);
        if (useinddb == null) {
            throw new RuntimeException("User not found");
        } else {
            useinddb.setUsername(user.getUsername());
            useinddb.setPassword(user.getPassword());
            userService.saveUser(useinddb);
        }
    }

}
