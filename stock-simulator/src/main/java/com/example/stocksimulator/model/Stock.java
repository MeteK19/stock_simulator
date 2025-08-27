package com.example.stocksimulator.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Stock {
    private final StringProperty symbol;
    private final DoubleProperty price;

    public Stock(String symbol, double price) {
        this.symbol = new SimpleStringProperty(symbol);
        this.price = new SimpleDoubleProperty(price);
    }

    public String getSymbol() {
        return symbol.get();
    }

    public StringProperty symbolProperty() {
        return symbol;
    }

    public double getPrice() {
        return price.get();
    }

    public DoubleProperty priceProperty() {
        return price;
    }

    // Eksik olan setPrice metodu:
    public void setPrice(double price) {
        this.price.set(price);
    }
}






