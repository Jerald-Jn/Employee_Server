package com.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.model.Task;
import com.service.TaskService;

import java.security.Principal;
import java.util.List;

@RestController()
@RequestMapping("/api/tasks")
// @CrossOrigin(origins = "*")
public class TaskController {

    TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
	public String hello(){
		return "hello";
	}

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task, Principal principal) {
        try {
            return ResponseEntity.ok(taskService.createTask(task, principal));
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get All Tasks with Pagination & Filtering
    @GetMapping()
    public ResponseEntity<List<Task>> getAllTasks(Principal principal, @RequestParam(required = false) String priority, @RequestParam(required = false) String status) {
        return ResponseEntity.ok(taskService.getAllTasks(principal,priority,status));
    }

    // Update Task
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable String id, @RequestBody Task taskDetails) {
        return ResponseEntity.ok(taskService.updateTask(id,taskDetails));
    }

    // Mark Task as Completed
    @PatchMapping("/{id}")
    public ResponseEntity<Task> completeTask(@PathVariable String id) {
        return ResponseEntity.ok(taskService.completeTask(id));
    }

    // Delete Task
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable String id) {
        return new ResponseEntity(taskService.deleteTask(id),HttpStatus.ACCEPTED);
    }
}
