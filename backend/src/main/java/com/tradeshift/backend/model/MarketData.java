package com.tradeshift.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarketData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String symbol;

    private double lastPrice;
    private double dailyHigh;
    private double dailyLow;

    private LocalDateTime updatedAt;

    public MarketData() {
        super();
    }

    //Optional convenience constructor for your DataLoader
    public MarketData(String symbol, double lastPrice, double dailyHigh, double dailyLow, LocalDateTime updatedAt) {
        this.symbol = symbol;
        this.lastPrice = lastPrice;
        this.dailyHigh = dailyHigh;
        this.dailyLow = dailyLow;
        this.updatedAt = updatedAt;
    }
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public double getLastPrice() {
		return lastPrice;
	}

	public void setLastPrice(double lastPrice) {
		this.lastPrice = lastPrice;
	}

	public double getDailyHigh() {
		return dailyHigh;
	}

	public void setDailyHigh(double dailyHigh) {
		this.dailyHigh = dailyHigh;
	}

	public double getDailyLow() {
		return dailyLow;
	}

	public void setDailyLow(double dailyLow) {
		this.dailyLow = dailyLow;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}
