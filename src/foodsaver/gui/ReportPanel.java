
package foodsaver.gui;

import foodsaver.manager.*;
import foodsaver.reports.SustainabilityReport;

import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {
    private SustainabilityReport report;
    private JTextArea reportArea;

    public ReportPanel(FoodManager foodManager,
                       DonationManager donationManager,
                       WasteManager wasteManager) {
        report = new SustainabilityReport(
            foodManager, donationManager, wasteManager
        );

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Sustainability Reports");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        add(heading, BorderLayout.NORTH);

        reportArea = new JTextArea();
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        reportArea.setEditable(false);
        reportArea.setMargin(new Insets(15, 15, 15, 15));

        add(new JScrollPane(reportArea), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Generate Report");
        refreshButton.addActionListener(e -> refresh());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.add(refreshButton);
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        reportArea.setText(
            report.generateReport() + "\n\n" +
            report.getRecommendation()
        );
    }
}
