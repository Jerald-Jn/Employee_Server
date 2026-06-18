package com.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.model.User;
import com.service.UserService;
import com.util.UserRequest;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

	UserService userService;
    
    public UserController(UserService userService) {
		this.userService = userService;
	}
    
	@GetMapping("")
	public String hello(){
		return "hello";
	}

	@PostMapping("/register")
	public ResponseEntity<String> addUser(@RequestBody User user) throws Exception {
		try {
			return new ResponseEntity<>(userService.addUser(user), HttpStatus.ACCEPTED);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return new ResponseEntity<>("",HttpStatus.BAD_REQUEST);
	}

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserRequest user){
		try {
        return new ResponseEntity<>(userService.login(user.getUsername(),user.getPassword()), HttpStatus.ACCEPTED);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
    }
}
