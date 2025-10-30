package com.tradeshift.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.tradeshift.backend.model.*;
import com.tradeshift.backend.repository.*;
import com.tradeshift.backend.websocket.PriceUpdate;

@Service
public class TradeService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired(required = false)
    private SimpMessagingTemplate messagingTemplate; // optional for WebSocket

    // ===================== BUY =====================
    @Transactional
    public void executeBuy(Long userId, String symbol, int quantity, double price) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        double totalCost = quantity * price;
        if (user.getBalance() < totalCost) {
            throw new RuntimeException("Insufficient funds");
        }

        user.setBalance(user.getBalance() - totalCost);
        userRepository.save(user);

        Portfolio portfolio = portfolioRepository.findByUser(user)
                .orElseGet(() -> {
                    Portfolio p = new Portfolio();
                    p.setName(user.getUsername() + "'s Portfolio");
                    p.setUser(user);
                    p.setTotalValue(0.0);
                    return portfolioRepository.save(p);
                });

        Optional<Asset> existingAsset = portfolio.getAssets().stream()
                .filter(a -> a.getSymbol().equals(symbol))
                .findFirst();

        if (existingAsset.isPresent()) {
            Asset asset = existingAsset.get();
            int newQuantity = asset.getQuantity() + quantity;
            double newAvgPrice =
                    ((asset.getQuantity() * asset.getPurchasePrice()) + (quantity * price)) / newQuantity;
            asset.setQuantity(newQuantity);
            asset.setPurchasePrice(newAvgPrice);
            assetRepository.save(asset);
        } else {
            Asset asset = new Asset();
            asset.setSymbol(symbol);
            asset.setQuantity(quantity);
            asset.setPurchasePrice(price);
            asset.setPortfolio(portfolio);
            assetRepository.save(asset);
        }

        Transaction tx = new Transaction();
        tx.setUser(user);
        tx.setSymbol(symbol);
        tx.setQuantity(quantity);
        tx.setPrice(price);
        tx.setType(TradeType.BUY);
        tx.setExecutedAt(LocalDateTime.now());
        transactionRepository.save(tx);

        // Optional WebSocket price push
        if (messagingTemplate != null) {
            PriceUpdate priceUpdate = new PriceUpdate(symbol, price);
            messagingTemplate.convertAndSend("/topic/prices", priceUpdate);
        }
    }

    // ===================== SELL =====================
    @Transactional
    public void executeSell(Long userId, String symbol, int quantity, double price) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Portfolio portfolio = portfolioRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));

        Asset asset = portfolio.getAssets().stream()
                .filter(a -> a.getSymbol().equals(symbol))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        if (asset.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient holdings");
        }

        int remaining = asset.getQuantity() - quantity;
        if (remaining == 0) {
            assetRepository.delete(asset);
        } else {
            asset.setQuantity(remaining);
            assetRepository.save(asset);
        }

        user.setBalance(user.getBalance() + (quantity * price));
        userRepository.save(user);

        Transaction tx = new Transaction();
        tx.setUser(user);
        tx.setSymbol(symbol);
        tx.setQuantity(quantity);
        tx.setPrice(price);
        tx.setType(TradeType.SELL);
        tx.setExecutedAt(LocalDateTime.now());
        transactionRepository.save(tx);

        // Optional WebSocket price push
        if (messagingTemplate != null) {
            PriceUpdate priceUpdate = new PriceUpdate(symbol, price);
            messagingTemplate.convertAndSend("/topic/prices", priceUpdate);
        }
    }

    // ===================== HISTORY =====================
    public List<Transaction> getUserTransactions(Long userId) {
        return transactionRepository.findByUserId(userId);
    }
}