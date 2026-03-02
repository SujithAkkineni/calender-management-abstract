package com.scheduler.controller;

import com.scheduler.dto.EventDTO;
import com.scheduler.entity.Event;
import com.scheduler.entity.User;
import com.scheduler.security.JwtTokenProvider;
import com.scheduler.service.EventService;
import com.scheduler.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:8080"})
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userService.getUserByUsername(username);
    }

    @PostMapping
    public ResponseEntity<EventDTO> createEvent(@RequestBody EventDTO eventDTO) {
        User user = getCurrentUser();
        eventDTO.setUserId(user.getId());
        EventDTO createdEvent = eventService.createEvent(eventDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEvent);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<EventDTO> updateEvent(@PathVariable Long eventId, @RequestBody EventDTO eventDTO) {
        EventDTO updatedEvent = eventService.updateEvent(eventId, eventDTO);
        return ResponseEntity.ok(updatedEvent);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventDTO> getEvent(@PathVariable Long eventId) {
        EventDTO event = eventService.getEventById(eventId);
        return ResponseEntity.ok(event);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long eventId) {
        eventService.deleteEvent(eventId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> getUserEvents() {
        User user = getCurrentUser();
        List<EventDTO> events = eventService.getUserEvents(user);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<EventDTO>> getEventsByStatus(@PathVariable Event.EventStatus status) {
        User user = getCurrentUser();
        List<EventDTO> events = eventService.getUserEventsByStatus(user, status);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/dateRange")
    public ResponseEntity<List<EventDTO>> getEventsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        User user = getCurrentUser();
        List<EventDTO> events = eventService.getUserEventsByDateRange(user, startDate, endDate);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/date")
    public ResponseEntity<List<EventDTO>> getEventsByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date) {
        User user = getCurrentUser();
        List<EventDTO> events = eventService.getUserEventsByDate(user, date);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/month")
    public ResponseEntity<List<EventDTO>> getEventsByMonth(
            @RequestParam int year,
            @RequestParam int month) {
        User user = getCurrentUser();
        List<EventDTO> events = eventService.getUserEventsByMonth(user, year, month);
        return ResponseEntity.ok(events);
    }
}
