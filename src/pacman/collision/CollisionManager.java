package pacman.collision;

import pacman.character.GameCharacter;
import pacman.maze.Maze;
import java.util.List;

public class CollisionManager {

    public boolean hitsCharacter(int row, int col, List<? extends GameCharacter> characters) {
        for (GameCharacter character : characters) {
            if (character.getRow() == row && character.getCol() == col) {
                return true;
            }
        }
        return false;
    }

    public boolean hitsWall(Maze maze, int row, int col) {
        if (maze.walkable(row, col) == false) {
            return true;
        } 
        else {
            return false;
        }
    }
}
