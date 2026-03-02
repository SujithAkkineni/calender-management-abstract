package com.scheduler.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.scheduler.entity.Event;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String location;
    private Event.EventStatus status;
    private Event.RecurrencePattern recurrencePattern;
    private LocalDateTime recurrenceEndDate;
    private Long userId;

    @JsonProperty("createdAt")
    private LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    private LocalDateTime updatedAt;
}
