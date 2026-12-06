package com.lesson.libraryMangementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lesson.libraryMangementSystem.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
        User findByUsername(String username);
}
