package com.example.stocksimulator.service;

import com.example.stocksimulator.model.Order;
import com.example.stocksimulator.model.PortfolioItem;
import com.example.stocksimulator.model.Stock;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TradeEngine {
    private double balance = 10000.0;
    private final ObservableList<PortfolioItem> portfolio = FXCollections.observableArrayList();

    public double getBalance() {
        return balance;
    }

    public ObservableList<PortfolioItem> getPortfolio() {
        return portfolio;
    }

    public void executeOrder(Order order) {
        Stock stock = order.getStock();
        int quantity = order.getQuantity();
        double totalPrice = stock.getPrice() * quantity;

        if (order.getType() == Order.Type.BUY) {
            if (balance >= totalPrice) {
                balance -= totalPrice;
                addToPortfolio(stock, quantity);
            }
        } else if (order.getType() == Order.Type.SELL) {
            PortfolioItem item = findPortfolioItem(stock);
            if (item != null && item.getQuantity() >= quantity) {
                balance += totalPrice;
                item.setQuantity(item.getQuantity() - quantity);
                if (item.getQuantity() == 0) {
                    portfolio.remove(item);
                }
            }
        }
    }

    private void addToPortfolio(Stock stock, int quantity) {
        PortfolioItem item = findPortfolioItem(stock);
        if (item != null) {
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            portfolio.add(new PortfolioItem(stock, quantity));
        }
    }

    private PortfolioItem findPortfolioItem(Stock stock) {
        for (PortfolioItem item : portfolio) {
            if (item.getStock().getSymbol().equals(stock.getSymbol())) {
                return item;
            }
        }
        return null;
    }
}


