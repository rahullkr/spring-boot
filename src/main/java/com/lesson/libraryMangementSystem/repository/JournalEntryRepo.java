package com.lesson.libraryMangementSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lesson.libraryMangementSystem.Entity.JournalEntity;

public interface JournalEntryRepo extends JpaRepository<JournalEntity, Long> {
    List<JournalEntity> findAllByUser_Username(String username); 

    Optional<JournalEntity> findByIdAndUser_Username(Long id, String username); 
}



