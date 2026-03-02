package com.scheduler.service;

import com.scheduler.dto.EventDTO;
import com.scheduler.entity.Event;
import com.scheduler.entity.User;
import com.scheduler.exception.ResourceNotFoundException;
import com.scheduler.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserService userService;

    public EventDTO createEvent(EventDTO eventDTO) {
        User user = userService.getUserById(eventDTO.getUserId());

        Event event = new Event();
        event.setTitle(eventDTO.getTitle());
        event.setDescription(eventDTO.getDescription());
        event.setStartTime(eventDTO.getStartTime());
        event.setEndTime(eventDTO.getEndTime());
        event.setLocation(eventDTO.getLocation());
        event.setStatus(eventDTO.getStatus() != null ? eventDTO.getStatus() : Event.EventStatus.SCHEDULED);
        event.setRecurrencePattern(eventDTO.getRecurrencePattern() != null ? eventDTO.getRecurrencePattern() : Event.RecurrencePattern.NONE);
        event.setRecurrenceEndDate(eventDTO.getRecurrenceEndDate());
        event.setUser(user);

        Event savedEvent = eventRepository.save(event);
        return convertToDTO(savedEvent);
    }

    public EventDTO updateEvent(Long eventId, EventDTO eventDTO) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

        event.setTitle(eventDTO.getTitle());
        event.setDescription(eventDTO.getDescription());
        event.setStartTime(eventDTO.getStartTime());
        event.setEndTime(eventDTO.getEndTime());
        event.setLocation(eventDTO.getLocation());
        event.setStatus(eventDTO.getStatus());
        event.setRecurrencePattern(eventDTO.getRecurrencePattern());
        event.setRecurrenceEndDate(eventDTO.getRecurrenceEndDate());

        Event updatedEvent = eventRepository.save(event);
        return convertToDTO(updatedEvent);
    }

    public EventDTO getEventById(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));
        return convertToDTO(event);
    }

    public void deleteEvent(Long eventId) {
        if (!eventRepository.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found with id: " + eventId);
        }
        eventRepository.deleteById(eventId);
    }

    public List<EventDTO> getUserEvents(User user) {
        return eventRepository.findByUser(user).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<EventDTO> getUserEventsByStatus(User user, Event.EventStatus status) {
        return eventRepository.findByUserAndStatus(user, status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<EventDTO> getUserEventsByDateRange(User user, LocalDateTime startDate, LocalDateTime endDate) {
        return eventRepository.findEventsByUserAndDateRange(user, startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<EventDTO> getUserEventsByDate(User user, LocalDateTime date) {
        LocalDateTime nextDay = date.plusDays(1);
        return eventRepository.findEventsByUserAndDate(user, date, nextDay).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<EventDTO> getUserEventsByMonth(User user, int year, int month) {
        return eventRepository.findEventsByUserAndMonth(user, year, month).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private EventDTO convertToDTO(Event event) {
        return new EventDTO(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getStartTime(),
                event.getEndTime(),
                event.getLocation(),
                event.getStatus(),
                event.getRecurrencePattern(),
                event.getRecurrenceEndDate(),
                event.getUser().getId(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
    }

    public Event getEventEntity(Long eventId) {
        return eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));
    }
}
