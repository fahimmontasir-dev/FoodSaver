
package foodsaver.utils;

import java.time.LocalDate;

// Provides validation methods for user input.
public class InputValidator {

    public static boolean isValidText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidQuantity(double quantity) {
        return quantity > 0 && Double.isFinite(quantity);
    }

    public static boolean isValidDate(LocalDate date) {
        return date != null;
    }

    public static boolean isValidFoodId(String id) {
        return id != null && id.matches("FOOD\\d{3,}");
    }
}
