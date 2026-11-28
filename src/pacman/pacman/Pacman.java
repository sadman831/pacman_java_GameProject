package pacman.pacman;

import pacman.character.GameCharacter;
import pacman.maze.Maze;
import java.awt.Color;
import java.awt.Graphics2D;

public class Pacman extends GameCharacter {

    private int directionRow;
    private int directionCol;
    private int nextDirectionRow;
    private int nextDirectionCol;

    public Pacman() {
        super(1, 1);
    }

    public int getDirectionRow() {
        return directionRow;
    }

    public int getDirectionCol() {
        return directionCol;
    }

    public void setNextDirection(int row, int col) {
        nextDirectionRow = row;
        nextDirectionCol = col;
    }

    public int nextRow() {
        return getRow() + nextDirectionRow;
    }

    public int nextCol() {
        return getCol() + nextDirectionCol;
    }

    public int movingRow() {
        return getRow() + directionRow;
    }

    public int movingCol() {
        return getCol() + directionCol;
    }

    public void setDirection(int row, int col) {
        directionRow = row;
        directionCol = col;
    }

    @Override
    public void reset() {
        super.reset();
        directionRow = 0;
        directionCol = 0;
        nextDirectionRow = 0;
        nextDirectionCol = 0;
    }

    @Override
    public Color getColor() {
        return Color.YELLOW;
    }

    @Override
    public void draw(Graphics2D graphics, int tick) {
        int x = getCol() * Maze.TILE;
        int y = getRow() * Maze.TILE;
        int angle = directionCol == -1 ? 180  : directionRow == -1 ? 90  : directionRow == 1 ? 270 : 0;
        int mouth = tick % 2 == 0 ? 35 : 10;

        graphics.setColor(getColor());
        graphics.fillArc(x+2, y+2, Maze.TILE-4, Maze.TILE-4, angle+mouth, 360-mouth*2);
    }
}
