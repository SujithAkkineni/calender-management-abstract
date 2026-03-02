package com.scheduler.repository;

import com.scheduler.entity.Event;
import com.scheduler.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByUser(User user);

    List<Event> findByUserAndStatus(User user, Event.EventStatus status);

    @Query("SELECT e FROM Event e WHERE e.user = :user AND e.startTime >= :startDate AND e.endTime <= :endDate ORDER BY e.startTime ASC")
    List<Event> findEventsByUserAndDateRange(
        @Param("user") User user,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );

    @Query("SELECT e FROM Event e WHERE e.user = :user AND e.startTime >= :startDate AND e.startTime < :nextDay ORDER BY e.startTime ASC")
    List<Event> findEventsByUserAndDate(
        @Param("user") User user,
        @Param("startDate") LocalDateTime startDate,
        @Param("nextDay") LocalDateTime nextDay
    );

    @Query("SELECT e FROM Event e WHERE e.user = :user AND YEAR(e.startTime) = :year AND MONTH(e.startTime) = :month ORDER BY e.startTime ASC")
    List<Event> findEventsByUserAndMonth(
        @Param("user") User user,
        @Param("year") int year,
        @Param("month") int month
    );
}
