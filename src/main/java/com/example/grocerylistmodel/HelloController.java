package com.example.grocerylistmodel;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import java.io.File;
import java.time.LocalDate;

public class HelloController {
    public Button notiifcationButton;
    public ImageView groceryImage;
    public TextField brandText;
    public TextField storeText;
    public DatePicker expirationDate;
    public TextField quantityText;
    public CheckBox stockChecked;
    public ListView<GroceryItem> ingredientList;
    public Button addRowBtn;
    public Button deleteRowBtn;
    public Text brandLabel;
    public Text storeLabel;
    public Text expirationLabel;
    public Text quantityLabel;
    public Button selectImageBtn;

    public void initialize() {
        brandText.setVisible(false);
        brandLabel.setVisible(false);
        storeText.setVisible(false);
        storeLabel.setVisible(false);
        expirationDate.setVisible(false);
        expirationLabel.setVisible(false);
        quantityText.setVisible(false);
        quantityLabel.setVisible(false);
        stockChecked.setVisible(false);
        groceryImage.setVisible(false);
        if (selectImageBtn != null) {
            selectImageBtn.setVisible(false);
        }

        ingredientList.setCellFactory((ListView<GroceryItem> groceryList) -> {
            ListCell<GroceryItem> cell = new ListCell<GroceryItem>() {
                TextField inputField = new TextField();
                HBox hbox = new HBox(inputField);

                protected void updateItem(GroceryItem item, boolean empty) {
                    super.updateItem(item, empty);
                    if (item != null && !empty) {
                        inputField.setPromptText("Enter your ingredient here");

                        // If the item already has an ingredient name, show it
                        if (item.getIngredient() != null && !item.getIngredient().isEmpty()) {
                            inputField.setText(item.getIngredient());
                        }

                        inputField.setOnAction(actionEvent -> {
                            System.out.println("User typed: " + inputField.getText());
                            item.setIngredient(inputField.getText());
                        });
                        setGraphic(hbox);
                    } else {
                        setGraphic(null);
                    }
                }
            };
            return cell;
        });

        ingredientList.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        ingredientSelected();
                    }
                }
        );
    }

    public void addRow() {
        GroceryItem newGrocery = new GroceryItem(null, "", "", 0);
        ingredientList.getItems().add(newGrocery);
        System.out.println("New Row: " + newGrocery);
    }

    public void deleteRow() {
        GroceryItem selectedItem = ingredientList.getSelectionModel().getSelectedItem();
        System.out.println("About to delete: " + selectedItem);
        if (selectedItem != null) {
            ingredientList.getItems().remove(selectedItem);
            GroceryItem.getGroceryList().remove(selectedItem);
            // Hide the detail fields when item is deleted
            hideDetailFields();
        }
    }

    private void hideDetailFields() {
        brandText.setVisible(false);
        brandLabel.setVisible(false);
        storeText.setVisible(false);
        storeLabel.setVisible(false);
        expirationDate.setVisible(false);
        expirationLabel.setVisible(false);
        quantityText.setVisible(false);
        quantityLabel.setVisible(false);
        stockChecked.setVisible(false);
        groceryImage.setVisible(false);
        if (selectImageBtn != null) {
            selectImageBtn.setVisible(false);
        }
    }

    public void ingredientSelected() {
        GroceryItem selectedItem = ingredientList.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            System.out.println("Ingredient selected: " + selectedItem);

            brandText.setVisible(true);
            brandLabel.setVisible(true);
            storeText.setVisible(true);
            storeLabel.setVisible(true);
            expirationDate.setVisible(true);
            expirationLabel.setVisible(true);
            quantityText.setVisible(true);
            quantityLabel.setVisible(true);
            stockChecked.setVisible(true);
            groceryImage.setVisible(true);
            if (selectImageBtn != null) {
                selectImageBtn.setVisible(true);
            }

            brandText.setText(selectedItem.getBrand() != null ? selectedItem.getBrand() : "");
            expirationDate.setValue(selectedItem.getExpirationDate());
            quantityText.setText(String.valueOf(selectedItem.getItemQuantity()));
            storeText.setText(selectedItem.getStore());
            stockChecked.setSelected(selectedItem.isInStock());
            if (selectedItem.getImage() != null) {
                groceryImage.setImage(selectedItem.getImage());
            } else {
                groceryImage.setImage(null);
            }
        }
    }

    public void imageSelected() {
        GroceryItem selectedItem = ingredientList.getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            System.out.println("No item selected");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Image for " + selectedItem.getIngredient());

        FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter(
                "Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp"
        );
        fileChooser.getExtensionFilters().add(imageFilter);

        File selectedFile = fileChooser.showOpenDialog(groceryImage.getScene().getWindow());

        if (selectedFile != null) {
            try {
                Image image = new Image(selectedFile.toURI().toString());

                groceryImage.setImage(image);

                selectedItem.setImage(image);

                System.out.println("Image loaded: " + selectedFile.getName());
            } catch (Exception e) {
                System.out.println("Error loading image: " + e.getMessage());
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not load image");
                alert.setContentText("Please select a valid image file.");
                alert.showAndWait();
            }
        }
        System.out.println("Image selected: " + selectedItem);

    }

    public void brandEntered() {
        String brand = brandText.getText();
        GroceryItem thisIngredient = ingredientList.getSelectionModel().getSelectedItem();
        if (thisIngredient != null) {
            thisIngredient.setBrand(brand);
            System.out.println("Brand saved: " + thisIngredient);
        }
    }

    public void expirationSelected() {
        LocalDate date = expirationDate.getValue();
        GroceryItem thisIngredient = ingredientList.getSelectionModel().getSelectedItem();
        if (thisIngredient != null) {
            thisIngredient.setExpirationDate(date);
            System.out.println("Expiration saved: " + thisIngredient);
        }
    }

    public void storeEntered() {
        String store = storeText.getText();
        GroceryItem thisIngredient = ingredientList.getSelectionModel().getSelectedItem();
        if (thisIngredient != null) {
            thisIngredient.setStore(store);
            System.out.println("Store saved: " + thisIngredient);
        }
    }

    public void quantityEntered() {
        String quantityStr = quantityText.getText();
        GroceryItem thisIngredient = ingredientList.getSelectionModel().getSelectedItem();
        if (thisIngredient != null) {
            try {
                int quantity = Integer.parseInt(quantityStr);
                thisIngredient.setItemQuantity(quantity);
                System.out.println("Quantity saved: " + thisIngredient);
            } catch (NumberFormatException e) {
                System.out.println("Invalid quantity entered");
            }
        }
    }

    public void stockCheckbox() {
        boolean isChecked = stockChecked.isSelected();
        GroceryItem thisIngredient = ingredientList.getSelectionModel().getSelectedItem();
        if (thisIngredient != null) {
            thisIngredient.setInStock(isChecked);
            System.out.println("Checkbox saved: " + thisIngredient);
        }
    }
}