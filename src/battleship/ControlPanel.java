package battleship;

import javax.swing.*;

public class ControlPanel extends JPanel {

    public ControlPanel(GameController controller) {

        JButton reset = new JButton("Play Again");
        JButton quit = new JButton("Quit");

        reset.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure?",
                    "Restart Game",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                controller.startNewGame();
            }
        });

        quit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Quit the game?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(reset);
        add(quit);
    }
}