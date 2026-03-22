package battleship;

import java.util.ArrayList;
import java.util.List;

public class Ship {

    private int size;
    private int hits = 0;
    private List<Cell> cells = new ArrayList<>();

    public Ship(int size) {
        this.size = size;
    }

    public void addCell(Cell cell) {
        cells.add(cell);
    }

    public void hit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }

    public List<Cell> getCells() {
        return cells;
    }
}