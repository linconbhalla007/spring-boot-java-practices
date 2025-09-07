package com.example.test_api_project.reactProject.controller;

import com.example.test_api_project.reactProject.entity.UserData;
import com.example.test_api_project.reactProject.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserRepo userRepository;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserData user) {
        try {
            userRepository.save(user);
            return new ResponseEntity<>("Registration successful", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Registration failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody UserData user) {
        UserData existingUser = userRepository.findByEmail(user.email);

        if (existingUser != null && existingUser.password.equals(user.password)) {
            return new ResponseEntity<>("Login successful", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Login failed. Check your email and password.", HttpStatus.UNAUTHORIZED);
        }
    }
}
