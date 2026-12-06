package com.lesson.libraryMangementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.lesson.libraryMangementSystem.Entity.User;
import com.lesson.libraryMangementSystem.repository.UserRepository;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public void saveUser(User user) {
        try {
            if (user == null || user.getPassword() == null || user.getPassword().isBlank()) {
                throw new IllegalArgumentException("User and password are required");
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to save user", ex);
        }
    }
    
    public User findByUsername(String username) {
        try {
            return userRepository.findByUsername(username);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to find user", ex);
        }
    }
    public User findById(Long id) {
        try {
            return userRepository.findById(id).orElse(null);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to find user", ex);
        }
    }
    public List<User> getAllUsers() {
        try {
            return userRepository.findAll();
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to retrieve users", ex);
        }
    }
    public void deleteUserById(Long id) {
        try {
            userRepository.deleteById(id);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to delete user", ex);
        }
    }
    
}
