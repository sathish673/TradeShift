package com.tradeshift.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.tradeshift.backend.model.MarketData;
import com.tradeshift.backend.service.MarketDataService;

@RestController
@RequestMapping("/api/marketdata")
public class MarketDataController {

    @Autowired
    private MarketDataService marketDataService;

    // Get all market data
    @GetMapping
    public List<MarketData> getAllMarketData() {
        return marketDataService.getAllMarketData();
    }

    // Get market data by symbol
    @GetMapping("/{symbol}")
    public MarketData getMarketDataBySymbol(@PathVariable String symbol) {
        return marketDataService.getMarketDataBySymbol(symbol);
    }

    // Add or update market data
    @PostMapping
    public MarketData saveOrUpdateMarketData(@RequestBody MarketData data) {
        return marketDataService.saveOrUpdateMarketData(data);
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public void deleteMarketData(@PathVariable Long id) {
        marketDataService.deleteMarketData(id);
    }
}