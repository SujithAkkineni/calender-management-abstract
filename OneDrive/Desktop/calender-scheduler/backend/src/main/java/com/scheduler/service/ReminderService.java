package com.scheduler.service;

import com.scheduler.dto.ReminderDTO;
import com.scheduler.entity.Event;
import com.scheduler.entity.Reminder;
import com.scheduler.exception.ResourceNotFoundException;
import com.scheduler.repository.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReminderService {

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private EventService eventService;

    public ReminderDTO createReminder(ReminderDTO reminderDTO) {
        Event event = eventService.getEventEntity(reminderDTO.getEventId());

        Reminder reminder = new Reminder();
        reminder.setMinutesBefore(reminderDTO.getMinutesBefore());
        reminder.setType(reminderDTO.getType());
        reminder.setStatus(Reminder.ReminderStatus.PENDING);
        reminder.setEvent(event);

        Reminder savedReminder = reminderRepository.save(reminder);
        return convertToDTO(savedReminder);
    }

    public ReminderDTO updateReminder(Long reminderId, ReminderDTO reminderDTO) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found with id: " + reminderId));

        reminder.setMinutesBefore(reminderDTO.getMinutesBefore());
        reminder.setType(reminderDTO.getType());
        reminder.setStatus(reminderDTO.getStatus());

        Reminder updatedReminder = reminderRepository.save(reminder);
        return convertToDTO(updatedReminder);
    }

    public ReminderDTO getReminderById(Long reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found with id: " + reminderId));
        return convertToDTO(reminder);
    }

    public void deleteReminder(Long reminderId) {
        if (!reminderRepository.existsById(reminderId)) {
            throw new ResourceNotFoundException("Reminder not found with id: " + reminderId);
        }
        reminderRepository.deleteById(reminderId);
    }

    public List<ReminderDTO> getRemindersForEvent(Long eventId) {
        Event event = eventService.getEventEntity(eventId);
        return reminderRepository.findByEvent(event).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ReminderDTO> getPendingRemindersForEvent(Long eventId) {
        Event event = eventService.getEventEntity(eventId);
        return reminderRepository.findByEventAndStatus(event, Reminder.ReminderStatus.PENDING).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ReminderDTO> getPendingRemindersByUser(Long userId) {
        return reminderRepository.findPendingRemindersByUser(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ReminderDTO> getUpcomingReminders() {
        return reminderRepository.findUpcomingReminders(LocalDateTime.now()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void markReminderAsSent(Long reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found with id: " + reminderId));
        reminder.setStatus(Reminder.ReminderStatus.SENT);
        reminderRepository.save(reminder);
    }

    public void markReminderAsFailed(Long reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found with id: " + reminderId));
        reminder.setStatus(Reminder.ReminderStatus.FAILED);
        reminderRepository.save(reminder);
    }

    private ReminderDTO convertToDTO(Reminder reminder) {
        return new ReminderDTO(
                reminder.getId(),
                reminder.getMinutesBefore(),
                reminder.getType(),
                reminder.getStatus(),
                reminder.getEvent().getId(),
                reminder.getCreatedAt(),
                reminder.getUpdatedAt()
        );
    }
}
