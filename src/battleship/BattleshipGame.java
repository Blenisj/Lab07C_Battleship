package battleship;

public class BattleshipGame {

    private GameBoard board;

    public BattleshipGame() {
        board = new GameBoard();
    }

    public GameBoard getBoard() {
        return board;
    }
}