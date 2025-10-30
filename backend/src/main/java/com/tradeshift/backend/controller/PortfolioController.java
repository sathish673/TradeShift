package com.tradeshift.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.tradeshift.backend.model.Portfolio;
import com.tradeshift.backend.model.Asset;
import com.tradeshift.backend.model.User;
import com.tradeshift.backend.service.PortfolioService;
import com.tradeshift.backend.service.UserService;

@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    @Autowired
    private UserService userService;

    //Get all portfolios for a user + cash balance
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getPortfoliosByUserId(@PathVariable Long userId) {
        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        List<Portfolio> portfolios = portfolioService.getPortfoliosByUser(user);

        Map<String, Object> response = new HashMap<>();
        response.put("cashBalance", user.getBalance());
        response.put("portfolios", portfolios);

        return ResponseEntity.ok(response);
    }

    //Get all assets inside a specific portfolio
    @GetMapping("/{portfolioId}/assets")
    public List<Asset> getAssetsByPortfolio(@PathVariable Long portfolioId) {
        return portfolioService.getAssetsByPortfolio(portfolioId);
    }

    // Update portfolio
    @PutMapping("/{portfolioId}")
    public Portfolio updatePortfolio(@PathVariable Long portfolioId, @RequestBody Portfolio portfolio) {
        return portfolioService.updatePortfolio(portfolioId, portfolio);
    }

    //Delete portfolio
    @DeleteMapping("/{portfolioId}")
    public String deletePortfolio(@PathVariable Long portfolioId) {
        portfolioService.deletePortfolio(portfolioId);
        return "Portfolio deleted successfully!";
    }
}
