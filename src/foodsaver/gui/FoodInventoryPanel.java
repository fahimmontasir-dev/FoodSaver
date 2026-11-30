
package foodsaver.gui;

import foodsaver.manager.FoodManager;
import foodsaver.storage.FoodFileManager;
import foodsaver.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class FoodInventoryPanel extends JPanel {
    private FoodManager foodManager;
    private FoodFileManager storage;
    private Runnable refreshCallback;

    private DefaultTableModel tableModel;
    private JTable table;

    public FoodInventoryPanel(FoodManager foodManager,
                              FoodFileManager storage,
                              Runnable refreshCallback) {
        this.foodManager = foodManager;
        this.storage = storage;
        this.refreshCallback = refreshCallback;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Food Inventory Management");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        add(heading, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Food Name", "Category", "Type",
                "Quantity (kg)", "Expiry Date", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(28);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton addButton = new JButton("Add Food");
        JButton deleteButton = new JButton("Delete Selected");
        JButton refreshButton = new JButton("Refresh");

        addButton.addActionListener(e -> addFood());
        deleteButton.addActionListener(e -> deleteFood());
        refreshButton.addActionListener(e -> refresh());

        buttons.add(addButton);
        buttons.add(deleteButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);
        refresh();
    }

    private void addFood() {
        JTextField nameField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField expiryField = new JTextField("2026-12-15");

        JComboBox<String> categoryBox = new JComboBox<>(
            new String[]{"Cooked Meals", "Bakery", "Fruits",
                "Vegetables", "Dairy", "Packaged Food", "Other"}
        );

        JComboBox<String> typeBox = new JComboBox<>(
            new String[]{"Perishable", "Packaged"}
        );

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Food Name:"));
        form.add(nameField);
        form.add(new JLabel("Category:"));
        form.add(categoryBox);
        form.add(new JLabel("Food Type:"));
        form.add(typeBox);
        form.add(new JLabel("Quantity (kg):"));
        form.add(quantityField);
        form.add(new JLabel("Expiry Date (YYYY-MM-DD):"));
        form.add(expiryField);

        int result = JOptionPane.showConfirmDialog(
            this, form, "Add Food Item",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        try {
            String name = nameField.getText().trim();
            double quantity = Double.parseDouble(quantityField.getText());
            LocalDate expiry = LocalDate.parse(expiryField.getText().trim());

            if (name.isEmpty() || !Double.isFinite(quantity) || quantity <= 0) {
                throw new IllegalArgumentException("Invalid food details.");
            }

            if (expiry.isBefore(LocalDate.now())) {
                throw new IllegalArgumentException(
                    "Expiry date cannot be in the past."
                );
            }

            String id = "FOOD" + System.currentTimeMillis();
            String category = (String) categoryBox.getSelectedItem();
            String type = (String) typeBox.getSelectedItem();

            FoodItem food;

            if (type.equals("Perishable")) {
                food = new PerishableFood(
                    id, name, category, quantity, expiry
                );
            } else {
                food = new PackagedFood(
                    id, name, category, quantity, expiry
                );
            }

            foodManager.addFood(food);
            storage.saveFoods(foodManager.getAllFoods());

            refresh();
            refreshCallback.run();

            JOptionPane.showMessageDialog(this,
                "Food added successfully!\nFood ID: " + id);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid details.\n" + ex.getMessage(),
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteFood() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a food item first.");
            return;
        }

        String id = tableModel.getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Delete this food item?", "Confirm",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            foodManager.deleteFood(id);
            storage.saveFoods(foodManager.getAllFoods());
            refresh();
            refreshCallback.run();
        }
    }

    public void refresh() {
        tableModel.setRowCount(0);

        for (FoodItem food : foodManager.getAllFoods()) {
            tableModel.addRow(new Object[]{
                food.getId(),
                food.getName(),
                food.getCategory(),
                food.getFoodType(),
                String.format("%.2f", food.getQuantityKg()),
                food.getExpiryDate(),
                food.getExpiryStatus()
            });
        }
    }
}
