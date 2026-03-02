package com.scheduler.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.scheduler.entity.Reminder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReminderDTO {
    private Long id;
    private Integer minutesBefore;
    private Reminder.ReminderType type;
    private Reminder.ReminderStatus status;
    private Long eventId;

    @JsonProperty("createdAt")
    private LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    private LocalDateTime updatedAt;
}
