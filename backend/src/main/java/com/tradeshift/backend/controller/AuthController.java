package com.tradeshift.backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tradeshift.backend.model.User;
import com.tradeshift.backend.repository.UserRepository;
import com.tradeshift.backend.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173") // allow frontend to call backend
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @Autowired
    private UserRepository userRepository;

    //Register a new user
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    //Authenticate and return JWT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        String token = authService.authenticate(user.getUsername(), user.getPassword());

        User loggedInUser = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("userId", loggedInUser.getId());
        response.put("username", loggedInUser.getUsername());

        return ResponseEntity.ok(response);
    }
}