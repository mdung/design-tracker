package com.designtracker.service;

import com.designtracker.dto.request.TimeEntryRequest;
import com.designtracker.dto.response.TimeEntryResponse;
import com.designtracker.exception.ResourceNotFoundException;
import com.designtracker.model.Project;
import com.designtracker.model.Task;
import com.designtracker.model.TimeEntry;
import com.designtracker.model.User;
import com.designtracker.repository.ProjectRepository;
import com.designtracker.repository.TaskRepository;
import com.designtracker.repository.TimeEntryRepository;
import com.designtracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimeEntryService {

    private final TimeEntryRepository timeEntryRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TimeEntryService(TimeEntryRepository timeEntryRepository, ProjectRepository projectRepository,
                           TaskRepository taskRepository, UserRepository userRepository) {
        this.timeEntryRepository = timeEntryRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TimeEntryResponse createTimeEntry(TimeEntryRequest request, Long userId) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        TimeEntry timeEntry = new TimeEntry();
        timeEntry.setProject(project);
        timeEntry.setHours(request.getHours());
        timeEntry.setDescription(request.getDescription());
        timeEntry.setDate(request.getDate());
        timeEntry.setUser(user);

        if (request.getTaskId() != null) {
            Task task = taskRepository.findById(request.getTaskId())
                    .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
            timeEntry.setTask(task);
        }

        timeEntry = timeEntryRepository.save(timeEntry);
        return mapToResponse(timeEntry);
    }

    public List<TimeEntryResponse> getAllTimeEntries() {
        return timeEntryRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<TimeEntryResponse> getTimeEntriesByProject(Long projectId) {
        return timeEntryRepository.findByProjectId(projectId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<TimeEntryResponse> getTimeEntriesByUser(Long userId) {
        return timeEntryRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public TimeEntryResponse getTimeEntryById(Long id) {
        TimeEntry timeEntry = timeEntryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time entry not found"));
        return mapToResponse(timeEntry);
    }

    @Transactional
    public TimeEntryResponse updateTimeEntry(Long id, TimeEntryRequest request) {
        TimeEntry timeEntry = timeEntryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time entry not found"));

        timeEntry.setHours(request.getHours());
        timeEntry.setDescription(request.getDescription());
        timeEntry.setDate(request.getDate());

        if (request.getTaskId() != null) {
            Task task = taskRepository.findById(request.getTaskId())
                    .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
            timeEntry.setTask(task);
        }

        timeEntry = timeEntryRepository.save(timeEntry);
        return mapToResponse(timeEntry);
    }

    @Transactional
    public void deleteTimeEntry(Long id) {
        if (!timeEntryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Time entry not found");
        }
        timeEntryRepository.deleteById(id);
    }

    private TimeEntryResponse mapToResponse(TimeEntry timeEntry) {
        TimeEntryResponse response = new TimeEntryResponse();
        response.setId(timeEntry.getId());
        response.setProjectId(timeEntry.getProject().getId());
        response.setProjectName(timeEntry.getProject().getName());
        response.setHours(timeEntry.getHours());
        response.setDescription(timeEntry.getDescription());
        response.setDate(timeEntry.getDate());
        response.setCreatedAt(timeEntry.getCreatedAt());
        response.setUpdatedAt(timeEntry.getUpdatedAt());

        if (timeEntry.getTask() != null) {
            response.setTaskId(timeEntry.getTask().getId());
            response.setTaskTitle(timeEntry.getTask().getTitle());
        }

        if (timeEntry.getUser() != null) {
            response.setUserId(timeEntry.getUser().getId());
            response.setUserName(timeEntry.getUser().getName());
        }

        return response;
    }
}

