module com.example.grocerylistmodel {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.grocerylistmodel to javafx.fxml;
    exports com.example.grocerylistmodel;
}