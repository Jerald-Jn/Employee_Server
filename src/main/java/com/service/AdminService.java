package com.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import com.dto.request.TaskRequest;
import com.dto.request.UserRequest;
import com.dto.response.TaskResponse;
import com.dto.response.UserResponse;
import com.exception.CustomRunTimeException;
import com.model.Task;
import com.model.User;
import com.repository.TaskRepository;
import com.repository.UserRepo;
import com.util.Util;

@Service
public class AdminService {

  UserRepo userRepo;
  Util util;
  TaskRepository taskRepository;

  Logger log = LoggerFactory.getLogger(AdminService.class); 

  public AdminService(UserRepo userRepo, Util util, TaskRepository taskRepository) {
    this.userRepo = userRepo;
    this.util = util;
    this.taskRepository = taskRepository;
  }

  public UserResponse createAdmin(UserRequest request) {
    if (util.valueNotNull(request)) {
      throw new CustomRunTimeException("Username & Password & Email can't be  null");
    }
    if (userRepo.findByUsername(request.getUsername()).isPresent()) {
      throw new BadCredentialsException("Username already exists");
    }
    request.setRole("ROLE_ADMIN");
    User user = util.userRequestToUser(request);
    user = userRepo.save(user);
    return util.userToUserResponse(user);
  }

  public TaskResponse createTask(TaskRequest request, String id) {
    Optional<User> user = userRepo.findById(id);
    if(!user.isPresent()) {
      throw new BadCredentialsException("User id not valid");
    }
    Task task = util.taskrequestToTask(request);
    task.setUserId(user.get().getId());
    Task savedTask = taskRepository.save(task);
    log.info("Task {} created by user {}", savedTask.getId(), user.get().getUsername());
    return util.taskToTaskResponse(savedTask);
  }

  public Page<UserResponse> getAllUsers(Pageable pageable) {
    int maxSize = 10;
    Pageable safePageable = PageRequest.of(
        pageable.getPageNumber(),
        Math.min(pageable.getPageSize(), maxSize));
    return userRepo.findAll(safePageable).map(util::userToUserResponse);
  }

  public Page<TaskResponse> getAllTasks(Pageable pageable) {
    int maxSize = 10;
    Pageable safePageable = PageRequest.of(
        pageable.getPageNumber(),
        Math.min(pageable.getPageSize(), maxSize));
    return taskRepository.findAll(safePageable).map(util::taskToTaskResponse);
  }

  public String deleteTask(String id) {
    Task task = util.getTask(id);
    taskRepository.delete(task);
    return task.getTitle() + " deleted";
  }

}
