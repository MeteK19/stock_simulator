module com.example.stocksimulator {
    requires javafx.controls;
    requires javafx.fxml;

    // FXML'in controller sınıflarına reflection ile erişebilmesi için
    opens com.example.stocksimulator.ui to javafx.fxml;

    exports com.example.stocksimulator;
}
