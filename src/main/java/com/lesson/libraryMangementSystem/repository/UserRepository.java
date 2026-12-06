package com.lesson.libraryMangementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.lesson.libraryMangementSystem.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
        User findByUsername(String username);

        @Override
        @EntityGraph(attributePaths = "journalEntries")
        List<User> findAll();
}
