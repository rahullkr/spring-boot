package com.lesson.libraryMangementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lesson.libraryMangementSystem.Entity.JournalEntity;

public interface JournalEntryRepo extends JpaRepository<JournalEntity, Long>{

}
