
package foodsaver;

import foodsaver.gui.FoodSaverFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

// Main entry point of the FoodSaver application.
public class Main {

    public static void main(String[] args) {

        // Applies the operating system's default interface appearance.
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.out.println("Using default interface theme.");
        }

        // Starts the GUI on Swing's Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            FoodSaverFrame application = new FoodSaverFrame();
            application.setVisible(true);
        });
    }
}
