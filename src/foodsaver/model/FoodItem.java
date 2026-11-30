
package foodsaver.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Abstract parent class representing common food item properties and behaviours.
public abstract class FoodItem {
    private String id;
    private String name;
    private String category;
    private double quantityKg;
    private LocalDate expiryDate;

    public FoodItem(String id, String name, String category,
                    double quantityKg, LocalDate expiryDate) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.quantityKg = quantityKg;
        this.expiryDate = expiryDate;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantityKg(double quantityKg) {
        this.quantityKg = quantityKg;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    // Determines whether food is expired, near expiry, or still fresh.
    public String getExpiryStatus() {
        long days = ChronoUnit.DAYS.between(
            LocalDate.now(), expiryDate
        );

        if (days < 0) {
            return "EXPIRED";
        } else if (days <= 3) {
            return "NEAR EXPIRY";
        }
        return "FRESH";
    }

    // Subclasses must provide their own food type and storage advice.
    public abstract String getFoodType();

    public abstract String getStorageAdvice();
}
