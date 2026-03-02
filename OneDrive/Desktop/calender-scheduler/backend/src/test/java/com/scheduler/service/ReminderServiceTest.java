package com.scheduler.service;

import com.scheduler.dto.ReminderDTO;
import com.scheduler.entity.Event;
import com.scheduler.entity.Reminder;
import com.scheduler.entity.User;
import com.scheduler.exception.ResourceNotFoundException;
import com.scheduler.repository.ReminderRepository;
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
public class ReminderServiceTest {

    @Mock
    private ReminderRepository reminderRepository;

    @Mock
    private EventService eventService;

    @InjectMocks
    private ReminderService reminderService;

    private User testUser;
    private Event testEvent;
    private Reminder testReminder;
    private ReminderDTO testReminderDTO;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");

        testEvent = new Event();
        testEvent.setId(1L);
        testEvent.setTitle("Meeting");
        testEvent.setUser(testUser);

        testReminder = new Reminder();
        testReminder.setId(1L);
        testReminder.setMinutesBefore(15);
        testReminder.setType(Reminder.ReminderType.IN_APP);
        testReminder.setStatus(Reminder.ReminderStatus.PENDING);
        testReminder.setEvent(testEvent);
        testReminder.setCreatedAt(LocalDateTime.now());
        testReminder.setUpdatedAt(LocalDateTime.now());

        testReminderDTO = new ReminderDTO();
        testReminderDTO.setId(1L);
        testReminderDTO.setMinutesBefore(15);
        testReminderDTO.setType(Reminder.ReminderType.IN_APP);
        testReminderDTO.setStatus(Reminder.ReminderStatus.PENDING);
        testReminderDTO.setEventId(1L);
    }

    @Test
    void testCreateReminderSuccess() {
        when(eventService.getEventEntity(1L)).thenReturn(testEvent);
        when(reminderRepository.save(any(Reminder.class))).thenReturn(testReminder);

        ReminderDTO result = reminderService.createReminder(testReminderDTO);

        assertNotNull(result);
        assertEquals(15, result.getMinutesBefore());
        assertEquals(Reminder.ReminderType.IN_APP, result.getType());
        verify(reminderRepository, times(1)).save(any(Reminder.class));
    }

    @Test
    void testUpdateReminderSuccess() {
        when(reminderRepository.findById(1L)).thenReturn(Optional.of(testReminder));
        when(reminderRepository.save(any(Reminder.class))).thenReturn(testReminder);

        ReminderDTO result = reminderService.updateReminder(1L, testReminderDTO);

        assertNotNull(result);
        assertEquals(15, result.getMinutesBefore());
        verify(reminderRepository, times(1)).save(any(Reminder.class));
    }

    @Test
    void testUpdateReminderNotFound() {
        when(reminderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> reminderService.updateReminder(999L, testReminderDTO));
    }

    @Test
    void testGetReminderByIdSuccess() {
        when(reminderRepository.findById(1L)).thenReturn(Optional.of(testReminder));

        ReminderDTO result = reminderService.getReminderById(1L);

        assertNotNull(result);
        assertEquals(15, result.getMinutesBefore());
    }

    @Test
    void testGetReminderByIdNotFound() {
        when(reminderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> reminderService.getReminderById(999L));
    }

    @Test
    void testDeleteReminderSuccess() {
        when(reminderRepository.existsById(1L)).thenReturn(true);

        reminderService.deleteReminder(1L);

        verify(reminderRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteReminderNotFound() {
        when(reminderRepository.existsById(999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> reminderService.deleteReminder(999L));
    }

    @Test
    void testGetRemindersForEventSuccess() {
        List<Reminder> reminders = Arrays.asList(testReminder);
        when(eventService.getEventEntity(1L)).thenReturn(testEvent);
        when(reminderRepository.findByEvent(testEvent)).thenReturn(reminders);

        List<ReminderDTO> result = reminderService.getRemindersForEvent(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(15, result.get(0).getMinutesBefore());
    }

    @Test
    void testGetPendingRemindersForEventSuccess() {
        List<Reminder> reminders = Arrays.asList(testReminder);
        when(eventService.getEventEntity(1L)).thenReturn(testEvent);
        when(reminderRepository.findByEventAndStatus(testEvent, Reminder.ReminderStatus.PENDING))
                .thenReturn(reminders);

        List<ReminderDTO> result = reminderService.getPendingRemindersForEvent(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetPendingRemindersByUserSuccess() {
        List<Reminder> reminders = Arrays.asList(testReminder);
        when(reminderRepository.findPendingRemindersByUser(1L)).thenReturn(reminders);

        List<ReminderDTO> result = reminderService.getPendingRemindersByUser(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetUpcomingRemindersSuccess() {
        List<Reminder> reminders = Arrays.asList(testReminder);
        when(reminderRepository.findUpcomingReminders(any(LocalDateTime.class))).thenReturn(reminders);

        List<ReminderDTO> result = reminderService.getUpcomingReminders();

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testMarkReminderAsSentSuccess() {
        when(reminderRepository.findById(1L)).thenReturn(Optional.of(testReminder));
        when(reminderRepository.save(any(Reminder.class))).thenReturn(testReminder);

        reminderService.markReminderAsSent(1L);

        verify(reminderRepository, times(1)).save(any(Reminder.class));
        assertEquals(Reminder.ReminderStatus.SENT, testReminder.getStatus());
    }

    @Test
    void testMarkReminderAsFailedSuccess() {
        when(reminderRepository.findById(1L)).thenReturn(Optional.of(testReminder));
        when(reminderRepository.save(any(Reminder.class))).thenReturn(testReminder);

        reminderService.markReminderAsFailed(1L);

        verify(reminderRepository, times(1)).save(any(Reminder.class));
        assertEquals(Reminder.ReminderStatus.FAILED, testReminder.getStatus());
    }
}
