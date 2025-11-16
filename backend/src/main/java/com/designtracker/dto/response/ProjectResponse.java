package com.designtracker.dto.response;

import com.designtracker.model.Project.Priority;
import com.designtracker.model.Project.ProjectStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponse {
    private Long id;
    private String name;
    private String description;
    private ProjectStatus status;
    private Priority priority;
    private Long clientId;
    private String clientName;
    private Long managerId;
    private String managerName;
    private LocalDateTime deadline;
    private Long createdById;
    private String createdByName;
    private List<Long> memberIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

