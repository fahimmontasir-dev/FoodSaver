
package foodsaver.gui;

import foodsaver.manager.*;
import foodsaver.model.*;
import foodsaver.storage.FoodFileManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class DonationPanel extends JPanel {
    private FoodManager foodManager;
    private DonationManager donationManager;
    private FoodFileManager storage;
    private Runnable refreshCallback;

    private DefaultTableModel tableModel;

    public DonationPanel(FoodManager foodManager,
                         DonationManager donationManager,
                         FoodFileManager storage,
                         Runnable refreshCallback) {
        this.foodManager = foodManager;
        this.donationManager = donationManager;
        this.storage = storage;
        this.refreshCallback = refreshCallback;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Food Donations");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        add(heading, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
            new String[]{"Donation ID", "Food ID", "Recipient",
                "Quantity (kg)", "Donation Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addButton = new JButton("Record Donation");
        addButton.addActionListener(e -> addDonation());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.add(addButton);
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    private void addDonation() {
        JTextField foodIdField = new JTextField();
        JTextField recipientField = new JTextField();
        JTextField quantityField = new JTextField();

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Food ID:"));
        form.add(foodIdField);
        form.add(new JLabel("Recipient Name:"));
        form.add(recipientField);
        form.add(new JLabel("Quantity (kg):"));
        form.add(quantityField);

        int result = JOptionPane.showConfirmDialog(
            this, form, "Record Food Donation",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        try {
            String foodId = foodIdField.getText().trim();
            String recipient = recipientField.getText().trim();
            double quantity = Double.parseDouble(quantityField.getText());

            FoodItem food = foodManager.findFoodById(foodId);

            if (food == null) {
                throw new IllegalArgumentException("Food item not found.");
            }

            if (recipient.isEmpty() || !Double.isFinite(quantity) || quantity <= 0) {
                throw new IllegalArgumentException("Invalid donation details.");
            }

            if (food.getExpiryStatus().equals("EXPIRED")) {
                throw new IllegalArgumentException(
                    "Expired food cannot be donated."
                );
            }

            if (quantity > food.getQuantityKg()) {
                throw new IllegalArgumentException(
                    "Not enough food available in inventory."
                );
            }

            foodManager.reduceQuantity(foodId, quantity);

            String donationId = "DON" + System.currentTimeMillis();

            FoodDonation donation = new FoodDonation(
                donationId, foodId, recipient,
                quantity, LocalDate.now()
            );

            donationManager.addDonation(donation);

            storage.saveFoods(foodManager.getAllFoods());
            storage.saveDonations(donationManager.getAllDonations());

            refresh();
            refreshCallback.run();

            JOptionPane.showMessageDialog(this,
                "Donation recorded successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(), "Donation Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refresh() {
        tableModel.setRowCount(0);

        for (FoodDonation donation : donationManager.getAllDonations()) {
            tableModel.addRow(new Object[]{
                donation.getDonationId(),
                donation.getFoodItemId(),
                donation.getRecipientName(),
                String.format("%.2f", donation.getQuantityKg()),
                donation.getDonationDate()
            });
        }
    }
}
