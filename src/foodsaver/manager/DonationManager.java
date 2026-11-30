
package foodsaver.manager;

import foodsaver.model.FoodDonation;
import java.util.ArrayList;

// Manages food donation records and calculates donated quantities.
public class DonationManager {
    private ArrayList<FoodDonation> donations;

    public DonationManager() {
        donations = new ArrayList<>();
    }

    public void addDonation(FoodDonation donation) {
        donations.add(donation);
    }

    public ArrayList<FoodDonation> getAllDonations() {
        return donations;
    }

    public double getTotalDonatedQuantity() {
        double total = 0;

        for (FoodDonation donation : donations) {
            total += donation.getQuantityKg();
        }

        return total;
    }

    // Searches for a donation using its ID.
    public FoodDonation findDonationById(String id) {
        for (FoodDonation donation : donations) {
            if (donation.getDonationId().equalsIgnoreCase(id)) {
                return donation;
            }
        }

        return null;
    }
}
