
package foodsaver.storage;

import foodsaver.model.*;
import foodsaver.manager.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;

// Handles saving and loading food, donation and waste records using text files.
public class FoodFileManager {

    private static final String FOOD_FILE = "data/foods.txt";
    private static final String DONATION_FILE = "data/donations.txt";
    private static final String WASTE_FILE = "data/waste.txt";

    public FoodFileManager() {
        try {
            Files.createDirectories(Paths.get("data"));
        } catch (IOException e) {
            System.out.println("Could not create data directory.");
        }
    }

    // Saves all food inventory records to a text file.
    public void saveFoods(ArrayList<FoodItem> foods) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FOOD_FILE))) {
            for (FoodItem food : foods) {
                String type = food.getFoodType();

                writer.write(type + "|" +
                        food.getId() + "|" +
                        clean(food.getName()) + "|" +
                        clean(food.getCategory()) + "|" +
                        food.getQuantityKg() + "|" +
                        food.getExpiryDate());

                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving food records: " + e.getMessage());
        }
    }

    // Reads saved food records and recreates the appropriate food objects.
    public ArrayList<FoodItem> loadFoods() {
        ArrayList<FoodItem> foods = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FOOD_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 6) continue;

                    String type = data[0];
                    String id = data[1];
                    String name = data[2];
                    String category = data[3];
                    double quantity = Double.parseDouble(data[4]);
                    LocalDate expiry = LocalDate.parse(data[5]);

                    if (type.equals("Perishable")) {
                        foods.add(new PerishableFood(id, name, category, quantity, expiry));
                    } else if (type.equals("Packaged")) {
                        foods.add(new PackagedFood(id, name, category, quantity, expiry));
                    }
                } catch (Exception e) {
                    System.out.println("Skipping invalid food record.");
                }
            }
        } catch (FileNotFoundException e) {
            // No saved records yet.
        } catch (IOException e) {
            System.out.println("Error loading food records: " + e.getMessage());
        }

        return foods;
    }

    // Saves donation records to a text file.
    public void saveDonations(ArrayList<FoodDonation> donations) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DONATION_FILE))) {
            for (FoodDonation donation : donations) {
                writer.write(donation.getDonationId() + "|" +
                        donation.getFoodItemId() + "|" +
                        clean(donation.getRecipientName()) + "|" +
                        donation.getQuantityKg() + "|" +
                        donation.getDonationDate());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving donations: " + e.getMessage());
        }
    }

    // Loads previously saved donation records.
    public ArrayList<FoodDonation> loadDonations() {
        ArrayList<FoodDonation> donations = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(DONATION_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 5) continue;

                    donations.add(new FoodDonation(
                            data[0], data[1], data[2],
                            Double.parseDouble(data[3]),
                            LocalDate.parse(data[4])
                    ));
                } catch (Exception e) {
                    System.out.println("Skipping invalid donation record.");
                }
            }
        } catch (FileNotFoundException e) {
            // No saved records yet.
        } catch (IOException e) {
            System.out.println("Error loading donations: " + e.getMessage());
        }

        return donations;
    }

    // Saves food waste records to a text file.
    public void saveWasteRecords(ArrayList<WasteManager.WasteRecord> records) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(WASTE_FILE))) {
            for (WasteManager.WasteRecord record : records) {
                writer.write(record.getWasteId() + "|" +
                        clean(record.getFoodName()) + "|" +
                        record.getQuantityKg() + "|" +
                        clean(record.getReason()) + "|" +
                        record.getWasteDate());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving waste records: " + e.getMessage());
        }
    }

    // Loads previously saved food waste records.
    public ArrayList<WasteManager.WasteRecord> loadWasteRecords() {
        ArrayList<WasteManager.WasteRecord> records = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(WASTE_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 5) continue;

                    records.add(new WasteManager.WasteRecord(
                            data[0], data[1],
                            Double.parseDouble(data[2]),
                            data[3], LocalDate.parse(data[4])
                    ));
                } catch (Exception e) {
                    System.out.println("Skipping invalid waste record.");
                }
            }
        } catch (FileNotFoundException e) {
            // No saved records yet.
        } catch (IOException e) {
            System.out.println("Error loading waste records: " + e.getMessage());
        }

        return records;
    }

    // Replaces characters that could interfere with the text file format.
    private String clean(String value) {
        if (value == null) return "";
        return value.replace("|", "/")
                    .replace("\n", " ")
                    .replace("\r", " ");
    }
}
