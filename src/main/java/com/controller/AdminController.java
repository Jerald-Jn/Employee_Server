package com.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.request.TaskRequest;
import com.dto.request.UserRequest;
import com.dto.response.TaskResponse;
import com.dto.response.UserResponse;
import com.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
  
  AdminService adminService;

  public AdminController(AdminService adminService) {
    this.adminService = adminService;
  }

  @PostMapping("/register")
  public ResponseEntity<UserResponse> addUser(@Valid @RequestBody UserRequest userRequest) {
    return new ResponseEntity<>(adminService.createAdmin(userRequest), HttpStatus.ACCEPTED);
  }

  @PostMapping("/createTask/{id}")
  public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request, @PathVariable(required = true) String id) {
    TaskResponse response = adminService.createTask(request,id);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @DeleteMapping("/task/{id}")
  public ResponseEntity<String> deleteTask(@PathVariable String id) {
    return new ResponseEntity<>(adminService.deleteTask(id), HttpStatus.OK);
  }

  @GetMapping("/allUsers")
	public ResponseEntity<Page<UserResponse>> getAllUsers(Pageable pageable) {
		return ResponseEntity.ok(adminService.getAllUsers(pageable));
	}

  @GetMapping("/allTasks")
  public ResponseEntity<Page<TaskResponse>> getAllTasks(Pageable pageable) {
    return ResponseEntity.ok(adminService.getAllTasks(pageable));
  }

}
