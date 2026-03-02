package com.scheduler.controller;

import com.scheduler.dto.ReminderDTO;
import com.scheduler.entity.User;
import com.scheduler.service.ReminderService;
import com.scheduler.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:8080"})
public class ReminderController {

    @Autowired
    private ReminderService reminderService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userService.getUserByUsername(username);
    }

    @PostMapping
    public ResponseEntity<ReminderDTO> createReminder(@RequestBody ReminderDTO reminderDTO) {
        ReminderDTO createdReminder = reminderService.createReminder(reminderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReminder);
    }

    @PutMapping("/{reminderId}")
    public ResponseEntity<ReminderDTO> updateReminder(@PathVariable Long reminderId, @RequestBody ReminderDTO reminderDTO) {
        ReminderDTO updatedReminder = reminderService.updateReminder(reminderId, reminderDTO);
        return ResponseEntity.ok(updatedReminder);
    }

    @GetMapping("/{reminderId}")
    public ResponseEntity<ReminderDTO> getReminder(@PathVariable Long reminderId) {
        ReminderDTO reminder = reminderService.getReminderById(reminderId);
        return ResponseEntity.ok(reminder);
    }

    @DeleteMapping("/{reminderId}")
    public ResponseEntity<Void> deleteReminder(@PathVariable Long reminderId) {
        reminderService.deleteReminder(reminderId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<ReminderDTO>> getRemindersForEvent(@PathVariable Long eventId) {
        List<ReminderDTO> reminders = reminderService.getRemindersForEvent(eventId);
        return ResponseEntity.ok(reminders);
    }

    @GetMapping("/event/{eventId}/pending")
    public ResponseEntity<List<ReminderDTO>> getPendingRemindersForEvent(@PathVariable Long eventId) {
        List<ReminderDTO> reminders = reminderService.getPendingRemindersForEvent(eventId);
        return ResponseEntity.ok(reminders);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<ReminderDTO>> getPendingReminders() {
        User user = getCurrentUser();
        List<ReminderDTO> reminders = reminderService.getPendingRemindersByUser(user.getId());
        return ResponseEntity.ok(reminders);
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<ReminderDTO>> getUpcomingReminders() {
        List<ReminderDTO> reminders = reminderService.getUpcomingReminders();
        return ResponseEntity.ok(reminders);
    }

    @PostMapping("/{reminderId}/mark-sent")
    public ResponseEntity<Void> markReminderAsSent(@PathVariable Long reminderId) {
        reminderService.markReminderAsSent(reminderId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{reminderId}/mark-failed")
    public ResponseEntity<Void> markReminderAsFailed(@PathVariable Long reminderId) {
        reminderService.markReminderAsFailed(reminderId);
        return ResponseEntity.noContent().build();
    }
}
