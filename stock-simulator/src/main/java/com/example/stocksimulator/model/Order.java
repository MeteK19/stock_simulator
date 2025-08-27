package com.example.stocksimulator.model;

public class Order {
    public enum Type { BUY, SELL }

    private final Type type;
    private final Stock stock;
    private final int quantity;

    public Order(Type type, Stock stock, int quantity) {
        this.type = type;
        this.stock = stock;
        this.quantity = quantity;
    }

    public Type getType() { return type; }
    public Stock getStock() { return stock; }
    public int getQuantity() { return quantity; }
}



