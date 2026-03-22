package battleship;

public class Cell {

    private boolean clicked;
    private CellState state = CellState.BLANK;
    private Ship ship;

    public boolean hasShip() { return ship != null; }

    public Ship getShip() { return ship; }

    public void setShip(Ship ship) { this.ship = ship; }

    public boolean isClicked() { return clicked; }
    public void setClicked(boolean value) { clicked = value; }

    public CellState getState() { return state; }
    public void setState(CellState state) { this.state = state; }
}