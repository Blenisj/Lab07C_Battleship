package battleship;

import javax.swing.*;
import java.awt.*;

public class BattleshipFrame extends JFrame {

    public BattleshipFrame() {
        setTitle("Battleship");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        GameController controller = new GameController();

        add(new BoardPanel(controller), BorderLayout.CENTER);
        add(new StatusPanel(controller), BorderLayout.NORTH);
        add(new ControlPanel(controller), BorderLayout.SOUTH);

        setVisible(true);
    }
}