package com.lesson.libraryMangementSystem.Entity;

import java.util.List;

import org.jspecify.annotations.NonNull;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity(name = "users")
@Data
public class User {
    @Id
    private long id;
    @NonNull
    private String username;
    @NonNull
    private String password;

    @OneToMany
    private List<JournalEntity> journalEntries;

}
