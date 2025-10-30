package com.tradeshift.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.tradeshift.backend.model.User;
import com.tradeshift.backend.config.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService; // centralized registration logic

    @Autowired
    private JwtUtil jwtUtil;

    //Register user (delegates to UserService)
    public User register(User user) {
        return userService.registerUser(user);
    }

    //Authenticate and return JWT token
    public String authenticate(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        if (authentication.isAuthenticated()) {
            String token = jwtUtil.generateToken(username);
            System.out.println("JWT Token generated for " + username + ": " + token);
            return token;
        } else {
            throw new RuntimeException("Invalid username or password");
        }
    }
}
