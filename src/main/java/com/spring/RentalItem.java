package com.spring;
import java.util.UUID;
abstract class RentalItem {
    private String itemName;
    private UUID itemID;
    private boolean available;

    public RentalItem(String itemName) {
        this.itemName = itemName;
        this.itemID = UUID.randomUUID();
        this.available = true;
    }

    // Getters y Setters
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public UUID getItemID() {
        return itemID;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Método abstracto para mostrar detalles
    public abstract void showDetails();
}