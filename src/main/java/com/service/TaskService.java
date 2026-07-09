package com.service;

import java.security.Principal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dto.request.TaskRequest;
import com.dto.response.TaskResponse;
import com.model.Task;
import com.model.User;
import com.repository.TaskRepository;
import com.util.Util;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final Util util;

    Logger log = LoggerFactory.getLogger(TaskService.class);

    public TaskService(TaskRepository taskRepository, Util util) {
        this.taskRepository = taskRepository;
        this.util = util;
    }

    public TaskResponse createTask(TaskRequest request, Principal principal) {
        User user = util.getCurrentUser(principal);
        Task task = util.taskrequestToTask(request);
        task.setUserId(user.getId());
        Task savedTask = taskRepository.save(task);
        log.info("Task {} created by user {}", savedTask.getId(), user.getUsername());
        return util.taskToTaskResponse(savedTask);
    }

    public TaskResponse updateTask(String id, TaskRequest request, Principal principal) {
        Task task = util.getTask(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());
        return util.taskToTaskResponse(taskRepository.save(task));
    }

    public TaskResponse completeTask(String id, Principal principal) {
        Task task = util.getTask(id);
        task.setStatus(task.getStatus().equals("COMPLETED")?"PENDING" : "COMPLETED");
        return util.taskToTaskResponse(taskRepository.save(task));
    }

    public Page<TaskResponse> getAllTasks(Principal principal, String priority, String status, Pageable pageable) {
        User user = util.getCurrentUser(principal);
        int maxSize = 10;
        Pageable safePageable = PageRequest.of(pageable.getPageNumber(), Math.min(pageable.getPageSize(), maxSize));
        Page<Task> tasks;
        if (!priority.isBlank() && !status.isBlank()) {
            tasks = taskRepository.findByUserIdAndPriorityAndStatus(user.getId(), priority, status, safePageable);
        } else if (!priority.isBlank()) {
            tasks = taskRepository.findByUserIdAndPriority(user.getId(), priority, safePageable);
        } else if (!status.isBlank()) {
            tasks = taskRepository.findByUserIdAndStatus(user.getId(), status, safePageable);
        } else {
            tasks = taskRepository.findByUserId(user.getId(), safePageable);
        }
        return util.convertTaskResponse(tasks);
    }

}