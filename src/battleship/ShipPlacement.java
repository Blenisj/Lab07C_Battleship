package battleship;

import java.util.Random;

public class ShipPlacement {

    private int[] ships = {5, 4, 3, 3, 2};
    private Random rand = new Random();

    public void placeShips(GameBoard board) {

        for (int size : ships) {
            boolean placed = false;

            while (!placed) {
                int row = rand.nextInt(10);
                int col = rand.nextInt(10);
                boolean horizontal = rand.nextBoolean();

                if (canPlace(board, row, col, size, horizontal)) {
                    Ship ship = new Ship(size);

                    for (int i = 0; i < size; i++) {
                        int nr = horizontal ? row : row + i;
                        int nc = horizontal ? col + i : col;

                        Cell cell = board.getCell(nr, nc);
                        cell.setShip(ship);
                        ship.addCell(cell);
                    }

                    board.addShip(ship);
                    placed = true;
                }
            }
        }
    }

    private boolean canPlace(GameBoard b, int r, int c, int size, boolean horiz) {
        for (int i = 0; i < size; i++) {
            int nr = horiz ? r : r + i;
            int nc = horiz ? c + i : c;

            if (nr >= 10 || nc >= 10) return false;
            if (b.getCell(nr, nc).hasShip()) return false;
        }
        return true;
    }
}