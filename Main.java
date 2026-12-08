import javax.swing.*;
import java.awt.*;

/**
 * Main class
 * Creates the SwingUtilities invoke later
 * Initializes the GamePanel object and adds sprites
 *
 * @author Purdue CS
 * @version April 10, 2026
 */

public class Main {

    // Main method for the program
    public static void main(String[] args) {
        // Run the GUI
        createGUI();
    }

    /*
     * Declares the invokeLater()
     * Sets up the JFrame and GamePanel
     * Adds sprites to the GamePanel
     */
    private static void createGUI() {
        SwingUtilities.invokeLater(() -> {
            // Initialize JFrame with the Coffee Crisis title
            JFrame frame = new JFrame("Coffee Crisis");

            // Initialize GamePanel with a neutral cafe-wall backdrop
            GamePanel panel = new GamePanel(Color.decode("#3b2a1d"));

            // Add the top-down cafe environment (drawn first so sprites sit on top)
            panel.addSprite(new CafeEnvironment(0, 0));

            // Add the barista character standing near the service counter
            panel.addSprite(new BaristaSprite(560, 240, 90));

            // Set up the frame parameters and make visible
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.add(panel);
            frame.setVisible(true);
        });
    }
}

