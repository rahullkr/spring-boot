package com.lesson.libraryMangementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import com.lesson.libraryMangementSystem.Entity.User;
import com.lesson.libraryMangementSystem.repository.UserRepository;

@Component 
public class UserDetailServiceImp implements UserDetailsService  {

    @Autowired 
    private UserRepository userRepository;
    @Override 
    public UserDetails loadUserByUsername(String username) {
        
        User user = userRepository.findByUsername(username);
        if (user != null) {
            return org.springframework.security.core.userdetails.User.builder()
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .authorities("USER")
                    .build();
        }
        throw new RuntimeException("User not found");
    }
}
