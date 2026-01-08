package com.example.smartreminder.controllers;

import com.example.smartreminder.entities.Reminder;
import com.example.smartreminder.repositories.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    @Autowired
    private ReminderRepository reminderRepository;

    @GetMapping
    public List<Reminder> getAllReminders() {
        return reminderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reminder> getReminderById(@PathVariable Long id) {
        Optional<Reminder> reminder = reminderRepository.findById(id);
        return reminder.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Reminder createReminder(@RequestBody Reminder reminder) {
    	reminder.setStatus("PENDING");
        return reminderRepository.save(reminder);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reminder> updateReminder(@PathVariable Long id, @RequestBody Reminder reminderDetails) {
        Optional<Reminder> optionalReminder = reminderRepository.findById(id);
        if (!optionalReminder.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Reminder reminder = optionalReminder.get();
        reminder.setTitle(reminderDetails.getTitle());
        reminder.setMessage(reminderDetails.getMessage());
        reminder.setEmail(reminderDetails.getEmail());
        reminder.setReminderTime(reminderDetails.getReminderTime());
        Reminder updatedReminder = reminderRepository.save(reminder);
        return ResponseEntity.ok(updatedReminder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReminder(@PathVariable Long id) {
        if (!reminderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        reminderRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
