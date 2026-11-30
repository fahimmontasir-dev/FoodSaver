
package foodsaver.reports;

import foodsaver.manager.FoodManager;
import foodsaver.manager.DonationManager;
import foodsaver.manager.WasteManager;

// Generates sustainability reports using food inventory, donation and waste data.
public class SustainabilityReport {

    private FoodManager foodManager;
    private DonationManager donationManager;
    private WasteManager wasteManager;

    public SustainabilityReport(FoodManager foodManager,
                                DonationManager donationManager,
                                WasteManager wasteManager) {
        this.foodManager = foodManager;
        this.donationManager = donationManager;
        this.wasteManager = wasteManager;
    }

    public double getTotalInventory() {
        return foodManager.getTotalFoodQuantity();
    }

    public double getTotalDonated() {
        return donationManager.getTotalDonatedQuantity();
    }

    public double getTotalWasted() {
        return wasteManager.getTotalWasteQuantity();
    }

    // Calculates the percentage of donated food out of all donated and wasted food.
    public double getRescueRate() {
        double donated = getTotalDonated();
        double wasted = getTotalWasted();
        double total = donated + wasted;

        if (total == 0) return 0;

        return (donated / total) * 100;
    }

    public String generateReport() {
        return String.format(
                "========== FOODSAVER SUSTAINABILITY REPORT ==========\n\n" +
                "Total Remaining Inventory: %.2f kg\n" +
                "Total Food Donated: %.2f kg\n" +
                "Total Food Wasted: %.2f kg\n" +
                "Food Rescue Rate: %.2f%%\n" +
                "Near Expiry Inventory: %.2f kg\n" +
                "Expired Inventory: %.2f kg\n\n" +
                "=====================================================",
                getTotalInventory(),
                getTotalDonated(),
                getTotalWasted(),
                getRescueRate(),
                foodManager.getNearExpiryQuantity(),
                foodManager.getExpiredQuantity()
        );
    }

    // Provides recommendations based on donation, waste and expiry data.
    public String getRecommendation() {
        if (getTotalWasted() > getTotalDonated()) {
            return "Recommendation: Improve food redistribution to reduce waste.";
        }

        if (foodManager.getNearExpiryQuantity() > 0) {
            return "Recommendation: Prioritise distributing food near its expiry date.";
        }

        return "Recommendation: Continue maintaining responsible food inventory.";
    }
}
