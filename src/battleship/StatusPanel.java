package battleship;

import javax.swing.*;
import java.awt.*;

public class StatusPanel extends JPanel {

    private JLabel status;

    public StatusPanel(GameController controller) {
        status = new JLabel("Game Started");
        add(status);

        Timer timer = new Timer(500, e -> {
            status.setText(
                    "Miss Streak: " + controller.getMissStreak() +
                            " | Strikes: " + controller.getStrikes() +
                            " | Hits: " + controller.getTotalHits() +
                            " | Misses: " + controller.getTotalMisses()
            );
        });
        timer.start();
    }
}