package com.example.stocksimulator.service;

import com.example.stocksimulator.model.Stock;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Random;

public class MarketDataGenerator {
    private final ObservableList<Stock> stocks = FXCollections.observableArrayList();
    private final Random random = new Random();

    public MarketDataGenerator() {
        stocks.addAll(
                new Stock("AAPL", 150.0),
                new Stock("GOOGL", 2800.0),
                new Stock("AMZN", 3300.0)
        );
    }

    public ObservableList<Stock> getStocks() {
        return stocks;
    }

    public void updatePrices() {
        for (Stock stock : stocks) {
            double change = (random.nextDouble() - 0.5) * 5;
            stock.setPrice(Math.max(1, stock.getPrice() + change));
        }
    }
}

