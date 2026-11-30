
package foodsaver.gui;

import foodsaver.manager.*;
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private FoodManager foodManager;
    private DonationManager donationManager;
    private WasteManager wasteManager;

    private JLabel inventoryLabel;
    private JLabel donatedLabel;
    private JLabel wastedLabel;
    private JLabel nearExpiryLabel;

    public DashboardPanel(FoodManager foodManager,
                          DonationManager donationManager,
                          WasteManager wasteManager) {
        this.foodManager = foodManager;
        this.donationManager = donationManager;
        this.wasteManager = wasteManager;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 248, 245));
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel heading = new JLabel("FoodSaver Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        add(heading, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 2, 15, 15));
        cards.setOpaque(false);

        inventoryLabel = createCard(cards, "Available Inventory");
        donatedLabel = createCard(cards, "Food Donated");
        wastedLabel = createCard(cards, "Food Wasted");
        nearExpiryLabel = createCard(cards, "Near Expiry");

        add(cards, BorderLayout.CENTER);
        refresh();
    }

    private JLabel createCard(JPanel panel, String title) {
        JPanel card = new JPanel(new BorderLayout(5, 15));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 230, 220)),
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel valueLabel = new JLabel("0.00 kg");
        valueLabel.setFont(new Font("Arial", Font.BOLD, 27));
        valueLabel.setForeground(new Color(35, 130, 75));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        panel.add(card);

        return valueLabel;
    }

    public void refresh() {
        inventoryLabel.setText(String.format("%.2f kg",
            foodManager.getTotalFoodQuantity()));

        donatedLabel.setText(String.format("%.2f kg",
            donationManager.getTotalDonatedQuantity()));

        wastedLabel.setText(String.format("%.2f kg",
            wasteManager.getTotalWasteQuantity()));

        nearExpiryLabel.setText(String.format("%.2f kg",
            foodManager.getNearExpiryQuantity()));
    }
}
