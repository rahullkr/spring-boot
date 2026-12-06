package com.lesson.libraryMangementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lesson.libraryMangementSystem.Entity.JournalEntity;
import com.lesson.libraryMangementSystem.repository.JournalEntryRepo;

@Component 
public class JournalService {
    @Autowired 
    private JournalEntryRepo journalEntryRepo;

    public void saveEntry(JournalEntity journalEntity) {
        journalEntryRepo.save(journalEntity);
    }

    public List<JournalEntity> getAllEntries() {
        return journalEntryRepo.findAll();
    }

    public JournalEntity getEntryById(long id) {
        return journalEntryRepo.findById(id).orElse(null);
    }
    public void deleteEntryById(long id) {
        journalEntryRepo.deleteById(id);
    }
    public void updateEntry(JournalEntity journalEntity) {
        journalEntryRepo.save(journalEntity);
    }

}
