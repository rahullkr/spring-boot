package com.lesson.libraryMangementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.lesson.libraryMangementSystem.Entity.JournalEntity;
import com.lesson.libraryMangementSystem.repository.JournalEntryRepo;

@Component 
public class JournalService {
    @Autowired 
    private JournalEntryRepo journalEntryRepo;

    public void saveEntry(JournalEntity journalEntity) {
        try {
            if (journalEntity == null) {
                throw new IllegalArgumentException("Journal entry is required");
            }
            journalEntryRepo.save(journalEntity);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to save journal entry", ex);
        }
    }

    public List<JournalEntity> getAllEntries() {
        try {
            return journalEntryRepo.findAll();
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to retrieve journal entries", ex);
        }
    }

    public JournalEntity getEntryById(long id) {
        try {
            return journalEntryRepo.findById(id).orElse(null);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to find journal entry", ex);
        }
    }
    public void deleteEntryById(long id) {
        try {
            journalEntryRepo.deleteById(id);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to delete journal entry", ex);
        }
    }
    public void updateEntry(JournalEntity journalEntity) {
        try {
            if (journalEntity == null) {
                throw new IllegalArgumentException("Journal entry is required");
            }
            journalEntryRepo.save(journalEntity);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to update journal entry", ex);
        }
    }

}
