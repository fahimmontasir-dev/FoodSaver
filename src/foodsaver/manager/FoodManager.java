
package foodsaver.manager;

import foodsaver.model.FoodItem;
import java.util.ArrayList;

// Manages food inventory, including adding, updating, deleting and tracking food.
public class FoodManager {
    private ArrayList<FoodItem> foodItems;

    public FoodManager() {
        foodItems = new ArrayList<>();
    }

    public void addFood(FoodItem food) {
        foodItems.add(food);
    }

    public ArrayList<FoodItem> getAllFoods() {
        return foodItems;
    }

    public FoodItem findFoodById(String id) {
        for (FoodItem food : foodItems) {
            if (food.getId().equalsIgnoreCase(id)) {
                return food;
            }
        }
        return null;
    }

    public boolean updateFood(String id, String name,
                              String category, double quantity,
                              java.time.LocalDate expiryDate) {
        FoodItem food = findFoodById(id);

        if (food == null) {
            return false;
        }

        food.setName(name);
        food.setCategory(category);
        food.setQuantityKg(quantity);
        food.setExpiryDate(expiryDate);

        return true;
    }

    public boolean deleteFood(String id) {
        FoodItem food = findFoodById(id);

        if (food == null) {
            return false;
        }

        foodItems.remove(food);
        return true;
    }

    public boolean reduceQuantity(String id, double quantity) {
        FoodItem food = findFoodById(id);

        // Prevents invalid quantities or reducing more food than available.
        if (food == null || quantity <= 0 ||
            quantity > food.getQuantityKg()) {
            return false;
        }

        food.setQuantityKg(food.getQuantityKg() - quantity);
        return true;
    }

    public double getTotalFoodQuantity() {
        double total = 0;

        for (FoodItem food : foodItems) {
            total += food.getQuantityKg();
        }

        return total;
    }

    // Calculates the total quantity of food that is close to its expiry date.
    public double getNearExpiryQuantity() {
        double total = 0;

        for (FoodItem food : foodItems) {
            if (food.getExpiryStatus().equals("NEAR EXPIRY")) {
                total += food.getQuantityKg();
            }
        }

        return total;
    }

    // Calculates the total quantity of expired food.
    public double getExpiredQuantity() {
        double total = 0;

        for (FoodItem food : foodItems) {
            if (food.getExpiryStatus().equals("EXPIRED")) {
                total += food.getQuantityKg();
            }
        }

        return total;
    }
}
