package com.tradeshift.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tradeshift.backend.model.Asset;
import com.tradeshift.backend.repository.AssetRepository;

@Service
public class PortfolioSummaryService {

    @Autowired
    private AssetRepository assetRepository;

    //Calculate total invested amount
    public double calculateTotalInvestment(Long portfolioId) {
        List<Asset> assets = assetRepository.findAll();
        return assets.stream()
                .filter(a -> a.getPortfolio() != null && a.getPortfolio().getId().equals(portfolioId))
                .mapToDouble(a -> a.getQuantity() * a.getPurchasePrice())
                .sum();
    }

    //Calculate current value (same as investment for now)
    public double calculateCurrentValue(Long portfolioId) {
        List<Asset> assets = assetRepository.findAll();
        return assets.stream()
                .filter(a -> a.getPortfolio() != null && a.getPortfolio().getId().equals(portfolioId))
                .mapToDouble(a -> a.getQuantity() * a.getPurchasePrice())
                .sum();
    }

    //Calculate Profit / Loss
    public double calculateProfitLoss(Long portfolioId) {
        double invested = calculateTotalInvestment(portfolioId);
        double current = calculateCurrentValue(portfolioId);
        return current - invested;
    }
}
