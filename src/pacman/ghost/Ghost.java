package pacman.ghost;

import pacman.character.GameCharacter;
import pacman.maze.Maze;
import java.awt.Color;
import java.awt.Graphics2D;

public class Ghost extends GameCharacter {

    private final Color color;

    public Ghost(int row, int col, Color color) {
        super(row, col);
        this.color = color;
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public void draw(Graphics2D graphics, int tick) {
        int x = getCol()*Maze.TILE;
        int y = getRow()*Maze.TILE;

        graphics.setColor(getColor());
        graphics.fillArc(x+2, y+2, Maze.TILE-4, Maze.TILE-4, 0, 180);
        graphics.fillRect(x+2, y+Maze.TILE/2, Maze.TILE-4, Maze.TILE/2-2);

        graphics.setColor(Color.WHITE);
        graphics.fillOval(x+6, y+7, 5, 7);
        graphics.fillOval(x+13, y+7, 5, 7);

        graphics.setColor(Color.BLUE);
        graphics.fillOval(x+8, y+10, 3, 3);
        graphics.fillOval(x+15, y+10, 3, 3);
    }
}
