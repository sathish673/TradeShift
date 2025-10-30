package com.tradeshift.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import com.tradeshift.backend.model.MarketData;
import com.tradeshift.backend.repository.MarketDataRepository;

@Service
public class MarketDataService {

    @Autowired
    private MarketDataRepository marketDataRepository;

    //Get all market data
    public List<MarketData> getAllMarketData() {
        return marketDataRepository.findAll();
    }

    //Get market data by symbol
    public MarketData getMarketDataBySymbol(String symbol) {
        return marketDataRepository.findBySymbol(symbol)
                .orElseThrow(() -> new RuntimeException("Symbol not found: " + symbol));
    }

    //Add or update market data
    public MarketData saveOrUpdateMarketData(MarketData data) {
        data.setUpdatedAt(LocalDateTime.now());
        return marketDataRepository.save(data);
    }

    //Delete symbol
    public void deleteMarketData(Long id) {
        marketDataRepository.deleteById(id);
    }
}