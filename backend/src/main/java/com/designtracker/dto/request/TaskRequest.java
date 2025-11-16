package com.designtracker.dto.request;

import com.designtracker.model.Task.Priority;
import com.designtracker.model.Task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskRequest {
    @NotNull
    private Long projectId;
    
    @NotBlank
    private String title;
    
    private String description;
    private TaskStatus status = TaskStatus.TO_DO;
    private Priority priority = Priority.MEDIUM;
    private Long assigneeId;
    private LocalDateTime dueDate;
    private Long parentTaskId;
}

