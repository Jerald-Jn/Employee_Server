package com.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.request.LoginRequest;
import com.dto.request.UserRequest;
import com.dto.response.LoginResponse;
import com.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

	UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping
	public String hello() {
		return "Welcome";
	}

	@PostMapping("/register")
	public ResponseEntity<?> addUser( @Valid @RequestBody UserRequest userRequest) {
			return new ResponseEntity<>(userService.addUser(userRequest), HttpStatus.ACCEPTED);
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
		return ResponseEntity.ok(userService.login(request));
	}

}
