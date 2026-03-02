package com.scheduler.service;

import com.scheduler.dto.EventDTO;
import com.scheduler.entity.Event;
import com.scheduler.entity.User;
import com.scheduler.exception.ResourceNotFoundException;
import com.scheduler.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private EventService eventService;

    private User testUser;
    private Event testEvent;
    private EventDTO testEventDTO;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");

        testEvent = new Event();
        testEvent.setId(1L);
        testEvent.setTitle("Team Meeting");
        testEvent.setDescription("Quarterly planning");
        testEvent.setStartTime(LocalDateTime.of(2024, 3, 15, 10, 0));
        testEvent.setEndTime(LocalDateTime.of(2024, 3, 15, 11, 0));
        testEvent.setLocation("Conference Room A");
        testEvent.setStatus(Event.EventStatus.SCHEDULED);
        testEvent.setRecurrencePattern(Event.RecurrencePattern.WEEKLY);
        testEvent.setUser(testUser);
        testEvent.setCreatedAt(LocalDateTime.now());
        testEvent.setUpdatedAt(LocalDateTime.now());

        testEventDTO = new EventDTO();
        testEventDTO.setId(1L);
        testEventDTO.setTitle("Team Meeting");
        testEventDTO.setDescription("Quarterly planning");
        testEventDTO.setStartTime(LocalDateTime.of(2024, 3, 15, 10, 0));
        testEventDTO.setEndTime(LocalDateTime.of(2024, 3, 15, 11, 0));
        testEventDTO.setLocation("Conference Room A");
        testEventDTO.setStatus(Event.EventStatus.SCHEDULED);
        testEventDTO.setRecurrencePattern(Event.RecurrencePattern.WEEKLY);
        testEventDTO.setUserId(1L);
    }

    @Test
    void testCreateEventSuccess() {
        when(userService.getUserById(1L)).thenReturn(testUser);
        when(eventRepository.save(any(Event.class))).thenReturn(testEvent);

        EventDTO result = eventService.createEvent(testEventDTO);

        assertNotNull(result);
        assertEquals("Team Meeting", result.getTitle());
        verify(eventRepository, times(1)).save(any(Event.class));
    }

    @Test
    void testUpdateEventSuccess() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));
        when(eventRepository.save(any(Event.class))).thenReturn(testEvent);

        EventDTO result = eventService.updateEvent(1L, testEventDTO);

        assertNotNull(result);
        assertEquals("Team Meeting", result.getTitle());
        verify(eventRepository, times(1)).save(any(Event.class));
    }

    @Test
    void testUpdateEventNotFound() {
        when(eventRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> eventService.updateEvent(999L, testEventDTO));
    }

    @Test
    void testGetEventByIdSuccess() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));

        EventDTO result = eventService.getEventById(1L);

        assertNotNull(result);
        assertEquals("Team Meeting", result.getTitle());
    }

    @Test
    void testGetEventByIdNotFound() {
        when(eventRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> eventService.getEventById(999L));
    }

    @Test
    void testDeleteEventSuccess() {
        when(eventRepository.existsById(1L)).thenReturn(true);

        eventService.deleteEvent(1L);

        verify(eventRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteEventNotFound() {
        when(eventRepository.existsById(999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> eventService.deleteEvent(999L));
    }

    @Test
    void testGetUserEventsSuccess() {
        List<Event> events = Arrays.asList(testEvent);
        when(eventRepository.findByUser(testUser)).thenReturn(events);

        List<EventDTO> result = eventService.getUserEvents(testUser);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Team Meeting", result.get(0).getTitle());
    }

    @Test
    void testGetUserEventsByStatusSuccess() {
        List<Event> events = Arrays.asList(testEvent);
        when(eventRepository.findByUserAndStatus(testUser, Event.EventStatus.SCHEDULED)).thenReturn(events);

        List<EventDTO> result = eventService.getUserEventsByStatus(testUser, Event.EventStatus.SCHEDULED);

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetUserEventsByDateRangeSuccess() {
        LocalDateTime start = LocalDateTime.of(2024, 3, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2024, 3, 31, 23, 59);
        List<Event> events = Arrays.asList(testEvent);
        when(eventRepository.findEventsByUserAndDateRange(testUser, start, end)).thenReturn(events);

        List<EventDTO> result = eventService.getUserEventsByDateRange(testUser, start, end);

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetUserEventsByMonthSuccess() {
        List<Event> events = Arrays.asList(testEvent);
        when(eventRepository.findEventsByUserAndMonth(testUser, 2024, 3)).thenReturn(events);

        List<EventDTO> result = eventService.getUserEventsByMonth(testUser, 2024, 3);

        assertNotNull(result);
        assertEquals(1, result.size());
    }
}
