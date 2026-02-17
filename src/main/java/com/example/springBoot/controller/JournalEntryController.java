package com.example.springBoot.controller;

import com.example.springBoot.model.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    Map<Long, JournalEntry> database = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAllJournalEntries() {
        return new ArrayList<>(database.values());
    }

    @PostMapping
    public void createJournalEntry(@RequestBody JournalEntry journalEntry) {
        database.put(journalEntry.getId(), journalEntry);
    }

    @GetMapping("id/{myId}")
    public JournalEntry findById(@PathVariable Long myId) {
        return database.get(myId);
    }

}
