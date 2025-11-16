package com.designtracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TimeEntryResponse {
    private Long id;
    private Long projectId;
    private String projectName;
    private Long taskId;
    private String taskTitle;
    private Long userId;
    private String userName;
    private BigDecimal hours;
    private String description;
    private LocalDate date;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

