package com.service;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.model.Task;
import com.repository.TaskRepository;
import com.repository.UserRepo;

@Service
public class TaskService {

    UserRepo userRepo;
    private TaskRepository taskRepository;

    public TaskService(UserRepo userRepo, TaskRepository taskRepository) {
        this.userRepo = userRepo;
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task, Principal principal) {
        String userId = userRepo.findByUsername(principal.getName()).getId();
        task.setUserId(userId);
        return taskRepository.save(task);
    }

    public Task updateTask(String id, Task taskDetails) {
        return taskRepository.findById(id).map(task -> {
            task.setTitle(taskDetails.getTitle());
            task.setDescription(taskDetails.getDescription());
            task.setPriority(taskDetails.getPriority());
            task.setStatus(taskDetails.getStatus());
            return taskRepository.save(task);
        }).get();
    }

    public Task completeTask(String id) {
        return taskRepository.findById(id).map(task -> {
            task.setStatus("COMPLETED");
            return taskRepository.save(task);
        }).get();
    }

    public String deleteTask(String id) {
        Task task = taskRepository.findById(id).get();
        taskRepository.delete(task);
        return "Task Deleted";
    }

    public List<Task> getAllTasks(Principal principal, String priority, String status) {
        String userId = userRepo.findByUsername(principal.getName()).getId();
        if (!priority.isBlank() && !status.isBlank()) {
            return taskRepository.findByUserIdAndPriorityAndStatus(userId, priority, status);
        } else if (!priority.isBlank()) {
            return taskRepository.findByUserIdAndPriority(userId, priority);
        } else if (!status.isBlank()) {
            return taskRepository.findByUserIdAndStatus(userId, status);
        } else {
            return taskRepository.findByUserId(userId);
        }
    }
    
}
