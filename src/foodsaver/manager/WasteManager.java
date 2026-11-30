
package foodsaver.manager;

import java.util.ArrayList;
import java.time.LocalDate;

// Manages food waste records and tracks the total wasted quantity.
public class WasteManager {

    public static class WasteRecord {
        private String wasteId;
        private String foodName;
        private double quantityKg;
        private String reason;
        private LocalDate wasteDate;

        public WasteRecord(String wasteId, String foodName,
                           double quantityKg, String reason,
                           LocalDate wasteDate) {
            this.wasteId = wasteId;
            this.foodName = foodName;
            this.quantityKg = quantityKg;
            this.reason = reason;
            this.wasteDate = wasteDate;
        }

        public String getWasteId() {
            return wasteId;
        }

        public String getFoodName() {
            return foodName;
        }

        public double getQuantityKg() {
            return quantityKg;
        }

        public String getReason() {
            return reason;
        }

        public LocalDate getWasteDate() {
            return wasteDate;
        }
    }

    private ArrayList<WasteRecord> wasteRecords;

    public WasteManager() {
        wasteRecords = new ArrayList<>();
    }

    public void addWasteRecord(WasteRecord record) {
        wasteRecords.add(record);
    }

    public ArrayList<WasteRecord> getAllWasteRecords() {
        return wasteRecords;
    }

    // Calculates the total quantity of food recorded as waste.
    public double getTotalWasteQuantity() {
        double total = 0;

        for (WasteRecord record : wasteRecords) {
            total += record.getQuantityKg();
        }

        return total;
    }
}
