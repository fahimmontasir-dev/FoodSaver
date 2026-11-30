
package foodsaver.gui;

import foodsaver.manager.*;
import foodsaver.storage.FoodFileManager;
import foodsaver.model.*;
import javax.swing.*;
import java.awt.*;

public class FoodSaverFrame extends JFrame {

    private FoodManager foodManager;
    private DonationManager donationManager;
    private WasteManager wasteManager;
    private FoodFileManager storage;

    private DashboardPanel dashboardPanel;
    private FoodInventoryPanel inventoryPanel;
    private DonationPanel donationPanel;
    private WasteTrackingPanel wastePanel;
    private ReportPanel reportPanel;

    public FoodSaverFrame() {
        setTitle("FoodSaver - Food Waste Management System");
        setSize(1100, 720);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        storage = new FoodFileManager();

        foodManager = new FoodManager();
        donationManager = new DonationManager();
        wasteManager = new WasteManager();

        // Load previously saved records.
        for (FoodItem food : storage.loadFoods()) {
            foodManager.addFood(food);
        }

        for (FoodDonation donation : storage.loadDonations()) {
            donationManager.addDonation(donation);
        }

        for (WasteManager.WasteRecord record : storage.loadWasteRecords()) {
            wasteManager.addWasteRecord(record);
        }

        // Create application panels.
        dashboardPanel = new DashboardPanel(
            foodManager, donationManager, wasteManager
        );

        inventoryPanel = new FoodInventoryPanel(
            foodManager, storage, this::refreshAll
        );

        donationPanel = new DonationPanel(
            foodManager, donationManager, storage, this::refreshAll
        );

        wastePanel = new WasteTrackingPanel(
            foodManager, wasteManager, storage, this::refreshAll
        );

        reportPanel = new ReportPanel(
            foodManager, donationManager, wasteManager
        );

        // Navigation tabs.
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Dashboard", dashboardPanel);
        tabs.addTab("Food Inventory", inventoryPanel);
        tabs.addTab("Donations", donationPanel);
        tabs.addTab("Waste Tracking", wastePanel);
        tabs.addTab("Reports", reportPanel);

        tabs.setFont(new Font("Arial", Font.BOLD, 14));

        add(tabs, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "FoodSaver | SDG 12: Responsible Consumption and Production"
        );

        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 5, 12, 5));
        footer.setForeground(new Color(65, 110, 75));

        add(footer, BorderLayout.SOUTH);

        getContentPane().setBackground(new Color(245, 248, 245));

        refreshAll();
    }

    private void refreshAll() {
        dashboardPanel.refresh();
        inventoryPanel.refresh();
        donationPanel.refresh();
        wastePanel.refresh();
        reportPanel.refresh();
    }
}
