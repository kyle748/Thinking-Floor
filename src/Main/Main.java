package Main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String titleString = "Thinking Floor Test";

        JFrame window = new JFrame();

        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle(titleString);


        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);
        window.pack();  // Causes the window to be sized to fit its components






        window.setLocationRelativeTo(null);     // SETS TO THE CENTER
        window.setVisible(true);    // ALWAYS DO LAST

        // Starts the "game loop"
        gamePanel.startGameThread();

        // Initialize the map

        // Create the window
    }
}