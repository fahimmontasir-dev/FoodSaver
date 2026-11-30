
package foodsaver.model;

import java.time.LocalDate;

// Represents a food donation made to a recipient.
public class FoodDonation {
    private String donationId;
    private String foodItemId;
    private String recipientName;
    private double quantityKg;
    private LocalDate donationDate;

    public FoodDonation(String donationId, String foodItemId,
                        String recipientName, double quantityKg,
                        LocalDate donationDate) {
        this.donationId = donationId;
        this.foodItemId = foodItemId;
        this.recipientName = recipientName;
        this.quantityKg = quantityKg;
        this.donationDate = donationDate;
    }

    public String getDonationId() {
        return donationId;
    }

    public String getFoodItemId() {
        return foodItemId;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public LocalDate getDonationDate() {
        return donationDate;
    }
}
