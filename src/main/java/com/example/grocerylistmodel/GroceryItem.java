package com.example.grocerylistmodel;
import javafx.scene.image.Image;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class GroceryItem implements Serializable {
    int itemQuantity;
    String ingredient;
    String brand;
    String store;
    LocalDate expirationDate;
    volatile Image image;
    boolean inStock;
    static ArrayList<GroceryItem> groceryList = new ArrayList<>();

    public GroceryItem(LocalDate expirationDate, String ingredient, String brand, int itemQuantity) {
        this.expirationDate = expirationDate;
        this.ingredient = ingredient;
        this.itemQuantity = itemQuantity;
        this.brand = brand;
        this.store = "";
        this.inStock = false;
        groceryList.add(this);
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String newBrand) {
        brand = newBrand;
    }

    public String getStore() {
        return store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public static ArrayList<GroceryItem> getGroceryList() {
        return groceryList;
    }

    public static void setGroceryList(ArrayList<GroceryItem> groceryList) {
        GroceryItem.groceryList = groceryList;
    }

    public String toString() {
        String description = "GroceryItem:";
        description += " ingredient: " + ingredient;
        description += " inStock: " + inStock;
        description += " store: " + store;
        description += " itemQuantity: " + itemQuantity;
        description += " brand: " + brand;
        description += " expirationDate: " + expirationDate;
        description += " image: " + image;
        return description;
    }
}