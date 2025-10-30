package com.tradeshift.backend.config;

import com.tradeshift.backend.model.MarketData;
import com.tradeshift.backend.repository.MarketDataRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final MarketDataRepository marketDataRepository;

    public DataLoader(MarketDataRepository marketDataRepository) {
        this.marketDataRepository = marketDataRepository;
    }

    @Override
    public void run(String... args) {
        // Only load data if table is empty
        if (marketDataRepository.count() == 0) {
            marketDataRepository.save(new MarketData("AAPL", 189.12, 190.50, 187.90, LocalDateTime.now()));
            marketDataRepository.save(new MarketData("GOOGL", 141.45, 142.00, 139.88, LocalDateTime.now()));
            marketDataRepository.save(new MarketData("TSLA", 211.32, 214.50, 208.30, LocalDateTime.now()));
            marketDataRepository.save(new MarketData("AMZN", 128.67, 129.90, 127.20, LocalDateTime.now()));
            System.out.println("✅ Sample market data loaded into database");
        }
    }
}