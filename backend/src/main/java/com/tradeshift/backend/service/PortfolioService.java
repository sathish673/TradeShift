package com.tradeshift.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tradeshift.backend.model.Portfolio;
import com.tradeshift.backend.model.Asset;
import com.tradeshift.backend.model.User;
import com.tradeshift.backend.model.MarketData;
import com.tradeshift.backend.repository.PortfolioRepository;
import com.tradeshift.backend.repository.AssetRepository;
import com.tradeshift.backend.repository.MarketDataRepository;

@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private MarketDataRepository marketDataRepository;

    //Create new portfolio
    public Portfolio createPortfolio(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    //Get all portfolios for a specific user
    public List<Portfolio> getPortfoliosByUser(User user) {
        return portfolioRepository.findAll().stream()
                .filter(p -> p.getUser() != null && p.getUser().getId().equals(user.getId()))
                .toList();
    }

    //Get portfolio by ID
    public Optional<Portfolio> getPortfolioById(Long id) {
        return portfolioRepository.findById(id);
    }

    //Add asset to portfolio
    public Asset addAssetToPortfolio(Long portfolioId, Asset asset) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found!"));
        asset.setPortfolio(portfolio);
        return assetRepository.save(asset);
    }

    //Get all assets in a portfolio and attach live market prices
    public List<Asset> getAssetsByPortfolio(Long portfolioId) {
        List<Asset> assets = assetRepository.findAll().stream()
                .filter(a -> a.getPortfolio() != null && a.getPortfolio().getId().equals(portfolioId))
                .toList();

        // Add current market price for each asset dynamically
        for (Asset asset : assets) {
            Optional<MarketData> marketDataOpt = marketDataRepository.findBySymbol(asset.getSymbol());
            marketDataOpt.ifPresent(marketData -> asset.setCurrentPrice(marketData.getLastPrice()));
        }

        return assets;
    }

    //Update portfolio
    public Portfolio updatePortfolio(Long portfolioId, Portfolio updatedPortfolio) {
        Portfolio existing = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found with ID: " + portfolioId));

        existing.setName(updatedPortfolio.getName());
        existing.setTotalValue(updatedPortfolio.getTotalValue());

        return portfolioRepository.save(existing);
    }

    //Delete portfolio
    public void deletePortfolio(Long id) {
        if (!portfolioRepository.existsById(id)) {
            throw new RuntimeException("Portfolio not found with ID: " + id);
        }
        portfolioRepository.deleteById(id);
    }
}
