package com.designtracker.service;

import com.designtracker.model.Project;
import com.designtracker.model.Task;
import com.designtracker.repository.ProjectRepository;
import com.designtracker.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public DashboardService(ProjectRepository projectRepository, TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalProjects = projectRepository.count();
        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.findByStatus(Task.TaskStatus.DONE).size();
        long inProgressTasks = taskRepository.findByStatus(Task.TaskStatus.IN_PROGRESS).size();
        
        stats.put("totalProjects", totalProjects);
        stats.put("totalTasks", totalTasks);
        stats.put("completedTasks", completedTasks);
        stats.put("inProgressTasks", inProgressTasks);
        
        return stats;
    }
}

