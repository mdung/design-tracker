package com.designtracker.dto.request;

import com.designtracker.model.Project.Priority;
import com.designtracker.model.Project.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProjectRequest {
    @NotBlank
    private String name;
    private String description;
    private ProjectStatus status = ProjectStatus.DRAFT;
    private Priority priority = Priority.MEDIUM;
    private Long clientId;
    private Long managerId;
    private LocalDateTime deadline;
    private List<Long> memberIds;
}

