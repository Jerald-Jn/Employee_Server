package com.service;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
// import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.auth.JwtUtils;
import com.dto.request.LoginRequest;
import com.dto.request.UserRequest;
import com.dto.response.LoginResponse;
import com.dto.response.UserResponse;
import com.exception.CustomRunTimeException;
import com.model.User;
import com.repository.UserRepo;
import com.util.Util;

@Service
public class UserService {

    AuthenticationManager authenticationManager;
    JwtUtils jwtUtils;
    UserRepo userRepo;
    Util util;

    UserService(AuthenticationManager authenticationManager, JwtUtils jwtUtils, UserRepo userRepo, Util util) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.userRepo = userRepo;
        this.util = util;
    }

    public UserResponse addUser(UserRequest userRequest) {
        if(util.valueNotNull(userRequest)) {
            throw new CustomRunTimeException("Username & Password & Email can't be null");
        }
        Optional<User> temp_user = userRepo.findByUsername(userRequest.getUsername());
        if (temp_user.isPresent()) {
            throw new BadCredentialsException("Username already exists");
        }
        userRequest.setRole("ROLE_USER");
        User user = util.userRequestToUser(userRequest);
        user = userRepo.save(user);
        return util.userToUserResponse(user);
    }

    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        if (!authentication.isAuthenticated()) {
            throw new BadCredentialsException("Invalid username or password");
        }
        String token = jwtUtils.generateToken(request.getUsername());
        return util.convertLoginResponse(request, token);
    }
}
