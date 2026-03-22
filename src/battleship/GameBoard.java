package battleship;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    private Cell[][] grid = new Cell[10][10];
    private List<Ship> ships = new ArrayList<>();

    public GameBoard() {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    public Cell getCell(int r, int c) {
        return grid[r][c];
    }

    public void addShip(Ship ship) {
        ships.add(ship);
    }

    public List<Ship> getShips() {
        return ships;
    }
}