package com.util;

import java.security.Principal;
import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.dto.ApiError;
import com.dto.request.LoginRequest;
import com.dto.request.TaskRequest;
import com.dto.request.UserRequest;
import com.dto.response.LoginResponse;
import com.dto.response.TaskResponse;
import com.dto.response.UserResponse;
import com.exception.CustomRunTimeException;
// import com.exception.ResourceNotFoundException;
import com.model.Task;
import com.model.User;
import com.repository.TaskRepository;
import com.repository.UserRepo;

@Component
public class Util {

  BCryptPasswordEncoder bCryptPasswordEncoder;
  UserRepo userRepo;
  TaskRepository taskRepository;

  

  public Util(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepo userRepo, TaskRepository taskRepository) {
    this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    this.userRepo = userRepo;
    this.taskRepository = taskRepository;
  }

  public TaskResponse taskToTaskResponse(Task task) {
    return TaskResponse.builder().id(task.getId()).title(task.getTitle()).description(task.getDescription())
        .priority(task.getPriority()).status(task.getStatus()).build();
  }

  public Task taskrequestToTask(TaskRequest taskRequest) {
    return Task.builder().title(taskRequest.getTitle()).description(taskRequest.getDescription())
        .priority(taskRequest.getPriority()).status(taskRequest.getStatus()).build();
  }

  public UserResponse userToUserResponse(User user) {
    return UserResponse.builder().id(user.getId()).username(user.getUsername()).email(user.getEmail())
        .role(user.getRole()).build();
  }

  public User userRequestToUser(UserRequest userRequest) {
    return User.builder().username(userRequest.getUsername())
        .password(bCryptPasswordEncoder.encode(userRequest.getPassword())).email(userRequest.getEmail())
        .role(userRequest.getRole()).build();
  }

  public LoginResponse convertLoginResponse(LoginRequest request, String token) {
    return LoginResponse.builder()
        .username(request.getUsername())
        .token(token)
        .role(userRepo.findByUsername(request.getUsername()).get().getRole())
        .build();
  }

  public ApiError convertApiError(String messge, int codeValue) {
    return ApiError.builder().message(messge).status(codeValue).timestamp(LocalDateTime.now()).build();
  }

  public Page<TaskResponse> convertTaskResponse(Page<Task> page) {
    return page.map(this::taskToTaskResponse);
  }

  public boolean valueNotNull(UserRequest userRequest) {
    if (userRequest.getUsername().equalsIgnoreCase("null") || userRequest.getPassword().equalsIgnoreCase("null")
        || userRequest.getEmail().equalsIgnoreCase("null")) {
      return true;
    }
    return false;
  }

  public User getCurrentUser(Principal principal) {
    return userRepo.findByUsername(principal.getName())
        .orElseThrow(() -> new CustomRunTimeException("User not found"));
  }

  public Task getTask(String id) {
    return taskRepository.findById(id)
        .orElseThrow(() -> new CustomRunTimeException("Task not found with id: " + id));
  }

}
