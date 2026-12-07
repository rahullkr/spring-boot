package com.lesson.libraryMangementSystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lesson.libraryMangementSystem.dto.JournalEntryRequest;
import com.lesson.libraryMangementSystem.dto.JournalEntryResponse;
import com.lesson.libraryMangementSystem.dto.JournalEntryUpdateRequest;
import com.lesson.libraryMangementSystem.service.JournalService;

@RestController
@RequestMapping("/api")
public class JournalEntryController {
    private final JournalService journalService;

    public JournalEntryController(JournalService journalService) {
        this.journalService = journalService;
    }

    @GetMapping("/journal-entries")
    public ResponseEntity<List<JournalEntryResponse>> getAllJournalEntries(Authentication authentication) {
        return ResponseEntity.ok(journalService.getAllEntries(authentication.getName()));
    }

    @GetMapping("/journal-entries/{id}")
    public ResponseEntity<JournalEntryResponse> getJournalEntryById(
            @PathVariable Long id,
            Authentication authentication) {
        return ResponseEntity.ok(journalService.getEntryById(id, authentication.getName()));
    }

    @DeleteMapping("/journal-entries/{id}")
    public ResponseEntity<Boolean> deleteJournalEntryById(
            @PathVariable Long id,
            Authentication authentication) {
        journalService.deleteEntryById(id, authentication.getName());
        return ResponseEntity.ok(true);
    }

    @PostMapping("/add-entry")
    public ResponseEntity<JournalEntryResponse> createEntry(
            @RequestBody JournalEntryRequest request,
            Authentication authentication) {
        JournalEntryResponse createdEntry = journalService.saveEntry(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEntry);
    }

    @PutMapping("/update-entry")
    public ResponseEntity<JournalEntryResponse> updateEntry(
            @RequestBody JournalEntryUpdateRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(journalService.updateEntry(request, authentication.getName()));
    }
}
