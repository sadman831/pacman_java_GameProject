package pacman.character;

import java.awt.Color;
import java.awt.Graphics2D;

public abstract class GameCharacter implements Movable {

    private int row;
    private int col;
    private final int startRow;
    private final int startCol;

    protected GameCharacter(int row, int col) {
        this.row = row;
        this.col = col;
        startRow = row;
        startCol = col;
    }

    public final int getRow() {
        return row;
    }

    public final int getCol() {
        return col;
    }

    @Override
    public void moveTo(int row, int col) {
        this.row = row;
        this.col = col;
    }

    @Override
    public void reset() {
        row = startRow;
        col = startCol;
    }

    public abstract Color getColor();
    public abstract void draw(Graphics2D graphics, int tick);
}
