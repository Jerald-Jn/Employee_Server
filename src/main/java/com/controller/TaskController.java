package com.controller;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dto.request.TaskRequest;
import com.dto.response.TaskResponse;
import com.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping()
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request, Principal principal) {
        TaskResponse response = taskService.createTask(request, principal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping()
    public ResponseEntity<Page<TaskResponse>> getAllTasks(Principal principal, @RequestParam(defaultValue = "") String priority, @RequestParam(defaultValue = "") String status, Pageable pageable) {
        return ResponseEntity.ok(taskService.getAllTasks(principal, priority, status, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable String id, @Valid @RequestBody TaskRequest request, Principal principal) {
        return ResponseEntity.ok(taskService.updateTask(id, request, principal));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> completeTask(@PathVariable String id, Principal principal) {
        return ResponseEntity.ok(taskService.completeTask(id, principal));
    }
    
}