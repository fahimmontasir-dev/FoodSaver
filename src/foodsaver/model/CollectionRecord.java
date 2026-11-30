
package foodsaver.model;

import java.time.LocalDate;

// Represents a record of a food donation collection.
public class CollectionRecord {
    private String collectionId;
    private String donationId;
    private String collectorName;
    private LocalDate collectionDate;
    private String status;

    public CollectionRecord(String collectionId, String donationId,
                            String collectorName, LocalDate collectionDate,
                            String status) {
        this.collectionId = collectionId;
        this.donationId = donationId;
        this.collectorName = collectorName;
        this.collectionDate = collectionDate;
        this.status = status;
    }

    public String getCollectionId() {
        return collectionId;
    }

    public String getDonationId() {
        return donationId;
    }

    public String getCollectorName() {
        return collectorName;
    }

    public LocalDate getCollectionDate() {
        return collectionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
