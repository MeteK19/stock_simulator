package com.example.stocksimulator.ui;

import com.example.stocksimulator.model.Order;
import com.example.stocksimulator.model.PortfolioItem;
import com.example.stocksimulator.model.Stock;
import com.example.stocksimulator.service.TradeEngine;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {

    @FXML
    private Label balanceLabel;
    @FXML
    private TableView<Stock> stockTable;
    @FXML
    private TableColumn<Stock, String> symbolColumn;
    @FXML
    private TableColumn<Stock, Double> priceColumn;
    @FXML
    private TextField quantityField;
    @FXML
    private TableView<PortfolioItem> portfolioTable;
    @FXML
    private TableColumn<PortfolioItem, String> portfolioSymbolColumn;
    @FXML
    private TableColumn<PortfolioItem, Integer> portfolioQuantityColumn;

    private final TradeEngine tradeEngine = new TradeEngine();
    private final ObservableList<Stock> stockList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Stock tablo sütunları
        symbolColumn.setCellValueFactory(data -> data.getValue().symbolProperty());
        priceColumn.setCellValueFactory(data -> data.getValue().priceProperty().asObject());

        // Portfolio tablo sütunları
        portfolioSymbolColumn.setCellValueFactory(data -> data.getValue().getStock().symbolProperty());
        portfolioQuantityColumn.setCellValueFactory(data -> data.getValue().quantityProperty().asObject());

        // Örnek veriler
        stockList.addAll(
                new Stock("AAPL", 150.0),
                new Stock("GOOG", 2800.0),
                new Stock("TSLA", 700.0)
        );
        stockTable.setItems(stockList);
        portfolioTable.setItems(tradeEngine.getPortfolio());

        updateBalanceLabel();
    }

    @FXML
    public void buyStock() {
        Stock selected = stockTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            int qty = Integer.parseInt(quantityField.getText());
            tradeEngine.executeOrder(new Order(Order.Type.BUY, selected, qty));
            updateBalanceLabel();
            portfolioTable.refresh();
        } catch (NumberFormatException e) {
            showAlert("Invalid quantity!");
        }
    }

    @FXML
    public void sellStock() {
        Stock selected = stockTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            int qty = Integer.parseInt(quantityField.getText());
            tradeEngine.executeOrder(new Order(Order.Type.SELL, selected, qty));
            updateBalanceLabel();
            portfolioTable.refresh();
        } catch (NumberFormatException e) {
            showAlert("Invalid quantity!");
        }
    }

    private void updateBalanceLabel() {
        balanceLabel.setText(String.format("Balance: $%.2f", tradeEngine.getBalance()));
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText(message);
        alert.showAndWait();
    }
}


