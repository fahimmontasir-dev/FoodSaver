
package foodsaver.model;

import java.time.LocalDate;

// Represents packaged food and inherits common properties from FoodItem.
public class PackagedFood extends FoodItem {

    public PackagedFood(String id, String name, String category,
                        double quantityKg, LocalDate expiryDate) {
        super(id, name, category, quantityKg, expiryDate);
    }

    @Override
    public String getFoodType() {
        return "Packaged";
    }

    @Override
    public String getStorageAdvice() {
        return "Store in a cool, dry place and inspect packaging.";
    }
}
