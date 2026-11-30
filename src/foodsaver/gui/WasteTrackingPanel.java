
package foodsaver.gui;

import foodsaver.manager.*;
import foodsaver.model.FoodItem;
import foodsaver.storage.FoodFileManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class WasteTrackingPanel extends JPanel {
    private FoodManager foodManager;
    private WasteManager wasteManager;
    private FoodFileManager storage;
    private Runnable refreshCallback;

    private DefaultTableModel tableModel;

    public WasteTrackingPanel(FoodManager foodManager,
                              WasteManager wasteManager,
                              FoodFileManager storage,
                              Runnable refreshCallback) {
        this.foodManager = foodManager;
        this.wasteManager = wasteManager;
        this.storage = storage;
        this.refreshCallback = refreshCallback;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Food Waste Tracking");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        add(heading, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
            new String[]{"Waste ID", "Food Name", "Quantity (kg)",
                "Reason", "Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addButton = new JButton("Record Food Waste");
        addButton.addActionListener(e -> addWaste());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.add(addButton);
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    private void addWaste() {
        JTextField foodIdField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField reasonField = new JTextField();

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Food ID:"));
        form.add(foodIdField);
        form.add(new JLabel("Quantity (kg):"));
        form.add(quantityField);
        form.add(new JLabel("Reason:"));
        form.add(reasonField);

        int result = JOptionPane.showConfirmDialog(
            this, form, "Record Food Waste",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        try {
            String foodId = foodIdField.getText().trim();
            double quantity = Double.parseDouble(quantityField.getText());
            String reason = reasonField.getText().trim();

            FoodItem food = foodManager.findFoodById(foodId);

            if (food == null) {
                throw new IllegalArgumentException("Food item not found.");
            }

            if (!Double.isFinite(quantity) || quantity <= 0 ||
                quantity > food.getQuantityKg() || reason.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please check the quantity and reason."
                );
            }

            foodManager.reduceQuantity(foodId, quantity);

            WasteManager.WasteRecord record =
                new WasteManager.WasteRecord(
                    "WASTE" + System.currentTimeMillis(),
                    food.getName(),
                    quantity,
                    reason,
                    LocalDate.now()
                );

            wasteManager.addWasteRecord(record);

            storage.saveFoods(foodManager.getAllFoods());
            storage.saveWasteRecords(wasteManager.getAllWasteRecords());

            refresh();
            refreshCallback.run();

            JOptionPane.showMessageDialog(this,
                "Waste record saved successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(), "Waste Tracking Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refresh() {
        tableModel.setRowCount(0);

        for (WasteManager.WasteRecord record :
             wasteManager.getAllWasteRecords()) {
            tableModel.addRow(new Object[]{
                record.getWasteId(),
                record.getFoodName(),
                String.format("%.2f", record.getQuantityKg()),
                record.getReason(),
                record.getWasteDate()
            });
        }
    }
}
