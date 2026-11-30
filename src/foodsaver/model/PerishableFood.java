
package foodsaver.model;

import java.time.LocalDate;

// Represents perishable food and inherits common properties from FoodItem.
public class PerishableFood extends FoodItem {

    public PerishableFood(String id, String name, String category,
                          double quantityKg, LocalDate expiryDate) {
        super(id, name, category, quantityKg, expiryDate);
    }

    @Override
    public String getFoodType() {
        return "Perishable";
    }

    @Override
    public String getStorageAdvice() {
        return "Keep refrigerated and monitor freshness regularly.";
    }
}
