package com.tradeshift.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

import com.tradeshift.backend.dto.TradeRequestDTO;
import com.tradeshift.backend.model.Transaction;
import com.tradeshift.backend.service.TradeService;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService tradeService;

    public TradeController(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    @PostMapping("/buy")
    public ResponseEntity<String> buyStock(@Valid @RequestBody TradeRequestDTO request) {
        tradeService.executeBuy(request.getUserId(),
                                request.getSymbol(),
                                request.getQuantity(),
                                request.getPrice());
        return ResponseEntity.ok("Buy order executed successfully!");
    }

    @PostMapping("/sell")
    public ResponseEntity<String> sellStock(@Valid @RequestBody TradeRequestDTO request) {
        tradeService.executeSell(request.getUserId(),
                                 request.getSymbol(),
                                 request.getQuantity(),
                                 request.getPrice());
        return ResponseEntity.ok("Sell order executed successfully!");
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Transaction>> getTransactionHistory(@PathVariable Long userId) {
        List<Transaction> history = tradeService.getUserTransactions(userId);
        return ResponseEntity.ok(history);
    }
}