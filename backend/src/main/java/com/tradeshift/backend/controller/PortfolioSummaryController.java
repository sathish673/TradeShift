package com.tradeshift.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tradeshift.backend.service.PortfolioSummaryService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/portfolio/summary")
public class PortfolioSummaryController {

    @Autowired
    private PortfolioSummaryService summaryService;

    @GetMapping("/{portfolioId}")
    public Map<String, Object> getPortfolioSummary(@PathVariable Long portfolioId) {
        double invested = summaryService.calculateTotalInvestment(portfolioId);
        double current = summaryService.calculateCurrentValue(portfolioId);
        double profitLoss = summaryService.calculateProfitLoss(portfolioId);

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalInvestment", invested);
        summary.put("currentValue", current);
        summary.put("profitLoss", profitLoss);
        summary.put("profitLossPercent", invested == 0 ? 0 : (profitLoss / invested) * 100);

        return summary;
    }
}