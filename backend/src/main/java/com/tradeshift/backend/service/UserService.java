package com.tradeshift.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tradeshift.backend.model.Portfolio;
import com.tradeshift.backend.model.User;
import com.tradeshift.backend.repository.PortfolioRepository;
import com.tradeshift.backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    //Register new user + create default portfolio
    public User registerUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already taken");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setBalance(10000.0); // default balance
        User savedUser = userRepository.save(user);

        //Automatically create a portfolio for this user
        Portfolio portfolio = new Portfolio();
        portfolio.setName(savedUser.getUsername() + "'s Portfolio");
        portfolio.setUser(savedUser);
        portfolio.setTotalValue(0.0);
        portfolioRepository.save(portfolio);

        return savedUser;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
