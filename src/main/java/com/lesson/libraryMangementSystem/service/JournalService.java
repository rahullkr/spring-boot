package com.lesson.libraryMangementSystem.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.lesson.libraryMangementSystem.Entity.JournalEntity;
import com.lesson.libraryMangementSystem.Entity.User;
import com.lesson.libraryMangementSystem.dto.JournalEntryRequest;
import com.lesson.libraryMangementSystem.dto.JournalEntryResponse;
import com.lesson.libraryMangementSystem.dto.JournalEntryUpdateRequest;
import com.lesson.libraryMangementSystem.repository.JournalEntryRepo;
import com.lesson.libraryMangementSystem.repository.UserRepository;

@Service
@Transactional
public class JournalService {
    private final JournalEntryRepo journalEntryRepo;
    private final UserRepository userRepository;

    public JournalService(JournalEntryRepo journalEntryRepo, UserRepository userRepository) {
        this.journalEntryRepo = journalEntryRepo;
        this.userRepository = userRepository;
    }

    public JournalEntryResponse saveEntry(JournalEntryRequest request, String username) {
        try {
            if (request == null) {
                throw new IllegalArgumentException("Journal entry is required");
            }
            User user = findUser(username);
            JournalEntity journalEntity = new JournalEntity();
            journalEntity.setTitle(request.title());
            journalEntity.setContent(request.content());
            journalEntity.setUser(user);
            return toResponse(journalEntryRepo.save(journalEntity));
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to save journal entry", ex);
        }
    }

    @Transactional(readOnly = true)
    public List<JournalEntryResponse> getAllEntries(String username) {
        try {
            return journalEntryRepo.findAllByUser_Username(username).stream()
                    .map(JournalService::toResponse)
                    .toList();
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to retrieve journal entries", ex);
        }
    }

    @Transactional(readOnly = true)
    public JournalEntryResponse getEntryById(Long id, String username) {
        try {
            return journalEntryRepo.findByIdAndUser_Username(id, username)
                    .map(JournalService::toResponse)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Journal entry not found"));
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to find journal entry", ex);
        }
    }

    public void deleteEntryById(Long id, String username) {
        try {
            JournalEntity journalEntity = findEntry(id, username);
            journalEntryRepo.delete(journalEntity);
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to delete journal entry", ex);
        }
    }

    public JournalEntryResponse updateEntry(JournalEntryUpdateRequest request, String username) {
        try {
            if (request == null || request.id() == null) {
                throw new IllegalArgumentException("Journal entry is required");
            }
            JournalEntity journalEntity = findEntry(request.id(), username);
            journalEntity.setTitle(request.title());
            journalEntity.setContent(request.content());
            return toResponse(journalEntryRepo.save(journalEntity));
        } catch (DataAccessException ex) {
            throw new IllegalStateException("Unable to update journal entry", ex);
        }
    }

    private User findUser(String username) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Authenticated user not found");
        }
        return user;
    }

    private JournalEntity findEntry(Long id, String username) {
        return journalEntryRepo.findByIdAndUser_Username(id, username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Journal entry not found"));
    }

    private static JournalEntryResponse toResponse(JournalEntity journalEntity) {
        return new JournalEntryResponse(
                journalEntity.getId(),
                journalEntity.getTitle(),
                journalEntity.getContent());
    }
}
