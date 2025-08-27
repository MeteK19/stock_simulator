package com.example.stocksimulator.model;

import javafx.beans.property.*;

public class PortfolioItem {
    private final Stock stock;
    private final IntegerProperty quantity = new SimpleIntegerProperty();

    public PortfolioItem(Stock stock, int quantity) {
        this.stock = stock;
        this.quantity.set(quantity);
    }

    public Stock getStock() { return stock; }
    public IntegerProperty quantityProperty() { return quantity; }
    public int getQuantity() { return quantity.get(); }
    public void setQuantity(int qty) { this.quantity.set(qty); }
}




