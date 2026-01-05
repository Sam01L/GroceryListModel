package com.example.grocerylistmodel;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.time.LocalDate;

public class HelloController {
    int itemQuantity;
    String ingredient;
    LocalDate expirationDate;

    public void GroceryList() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
