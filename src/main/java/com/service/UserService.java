package com.service;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.JwtUtils;
import com.model.User;
import com.repository.UserRepo;

@Service
public class UserService {

    AuthenticationManager authenticationManager;
    JwtUtils jwtUtils;
    UserRepo userRepo;
    BCryptPasswordEncoder bCryptPasswordEncoder;

    UserService(AuthenticationManager authenticationManager, JwtUtils jwtUtils, UserRepo userRepo,
            BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.userRepo = userRepo;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public String addUser(User user) {
        List<User> users = userRepo.findAll();
        for (User tempUser : users) {
            if (tempUser.getUsername().equals(user.getUsername())) {
                return user.getUsername() + " is alrady registered";
            }
        }
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER");
        }
        user = userRepo.save(user);
        return user.getUsername() + " registered";
    }

    public String login(String userName, String password) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userName, password));
        if (authentication.isAuthenticated()) {
            String token = jwtUtils.generateToken(userName);
            return token;
        } else {
            return "Invalid credentials";
        }
    }
}
