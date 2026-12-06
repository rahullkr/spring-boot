package com.lesson.libraryMangementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.lesson.libraryMangementSystem.Entity.JournalEntity;
import com.lesson.libraryMangementSystem.service.JournalService;
import org.springframework.http.ResponseEntity;

import java.util.*;
@RestController 
@RequestMapping ("/api")
public class JournalEntryController {
    @Autowired 
    private JournalService journalService;


    @GetMapping ("/journal-entries")
    public ResponseEntity<List<JournalEntity>> getAllJournalEntries() {
        return ResponseEntity.ok(journalService.getAllEntries());
    }
    @GetMapping ("/journal-entries/{id}")
    public ResponseEntity<JournalEntity> getJournalEntryById(@PathVariable long id) {
        return ResponseEntity.ok(journalService.getEntryById(id));
    }
    @DeleteMapping("/journal-entries/{id}")
    public ResponseEntity<Boolean> deleteJournalEntryById(@PathVariable long id) {
        journalService.deleteEntryById(id);
        return ResponseEntity.ok(false);
    }

    @PostMapping ("/add-entry")
    public ResponseEntity<Boolean> createEntry(@RequestBody JournalEntity myEntity){
        journalService.saveEntry(myEntity);
        return ResponseEntity.ok(true);
    }
    @PutMapping ("/update-entry")
    public ResponseEntity<Boolean> updateEntry(@RequestBody JournalEntity myEntity){
     journalService.updateEntry(myEntity);
     return ResponseEntity.ok(true);
    }   
}
