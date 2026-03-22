package battleship;

import javax.swing.*;

public class GameController {

    private GameBoard board;

    private int missStreak = 0;
    private int strikes = 0;
    private int totalHits = 0;
    private int totalMisses = 0;

    private BoardPanel boardPanel; // for reset
    private boolean gameOver = false;

    public GameController() {
        startNewGame();
    }

    public void setBoardPanel(BoardPanel panel) {
        this.boardPanel = panel;
    }

    public void startNewGame() {
        board = new GameBoard();
        new ShipPlacement().placeShips(board);

        missStreak = 0;
        strikes = 0;
        totalHits = 0;
        totalMisses = 0;
        gameOver = false;

        if (boardPanel != null) {
            boardPanel.resetBoard();
        }
    }

    public boolean fire(int row, int col) {

        if (gameOver) return false;

        Cell cell = board.getCell(row, col);

        if (cell.isClicked()) return false;

        cell.setClicked(true);

        if (cell.hasShip()) {
            cell.setState(CellState.HIT);
            totalHits++;
            missStreak = 0;

            Ship ship = cell.getShip();
            ship.hit();

            if (ship.isSunk()) {
                JOptionPane.showMessageDialog(null, "You sunk a ship!");
            }

            if (totalHits == 17) {
                gameOver = true;
                JOptionPane.showMessageDialog(null, "YOU WIN!");
                promptReplay();
            }

        } else {
            cell.setState(CellState.MISS);
            totalMisses++;
            missStreak++;

            if (missStreak == 5) {
                strikes++;
                missStreak = 0;

                if (strikes == 3) {
                    gameOver = true;
                    JOptionPane.showMessageDialog(null, "YOU LOSE!");
                    promptReplay();
                }
            }
        }

        return true;
    }

    private void promptReplay() {
        int choice = JOptionPane.showConfirmDialog(
                null,
                "Play Again?",
                "Game Over",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            startNewGame();
        } else {
            System.exit(0);
        }
    }

    public GameBoard getBoard() { return board; }
    public int getMissStreak() { return missStreak; }
    public int getStrikes() { return strikes; }
    public int getTotalHits() { return totalHits; }
    public int getTotalMisses() { return totalMisses; }
}