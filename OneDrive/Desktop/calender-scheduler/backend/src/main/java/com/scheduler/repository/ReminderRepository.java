package com.scheduler.repository;

import com.scheduler.entity.Reminder;
import com.scheduler.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByEvent(Event event);

    List<Reminder> findByEventAndStatus(Event event, Reminder.ReminderStatus status);

    @Query("SELECT r FROM Reminder r WHERE r.event.user.id = :userId AND r.status = 'PENDING'")
    List<Reminder> findPendingRemindersByUser(@Param("userId") Long userId);

    @Query("SELECT r FROM Reminder r WHERE r.event.startTime > :now AND r.status = 'PENDING'")
    List<Reminder> findUpcomingReminders(@Param("now") LocalDateTime now);
}
