package battleship;

import javax.swing.*;
import java.awt.*;

public class BoardPanel extends JPanel {

    private JButton[][] buttons = new JButton[10][10];
    private GameController controller;

    public BoardPanel(GameController controller) {
        this.controller = controller;
        controller.setBoardPanel(this);

        setLayout(new GridLayout(10, 10));

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {

                JButton btn = new JButton("~");
                buttons[r][c] = btn;

                int row = r, col = c;

                btn.addActionListener(e -> {
                    if (controller.fire(row, col)) {
                        Cell cell = controller.getBoard().getCell(row, col);

                        if (cell.getState() == CellState.HIT) {
                            btn.setText("X");
                        } else {
                            btn.setText("M");
                        }
                        btn.setEnabled(false);
                    }
                });

                add(btn);
            }
        }
    }

    public void resetBoard() {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                buttons[r][c].setText("~");
                buttons[r][c].setEnabled(true);
            }
        }
    }
}