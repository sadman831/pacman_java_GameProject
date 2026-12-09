package pacman.rendering;

import pacman.character.GameCharacter;
import pacman.maze.Maze;
import pacman.score.ScoreManager;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.List;

public class GameRenderer {

    public void draw(Graphics2D g, Maze maze, List<? extends GameCharacter> characters, ScoreManager score, int tick,
        boolean gameOver, boolean won) {

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, Maze.WIDTH, Maze.HEIGHT + 55);

        drawMaze(g, maze);
        drawCharacters(g, characters, tick);
        drawInfo(g, score);

        if (gameOver || won) {
            drawEndScreen(g, score, gameOver, won);
        }
    }

    private void drawMaze(Graphics2D g, Maze maze) {
        for (int row = 0; row < Maze.ROWS; row++) {
            for (int col = 0; col < Maze.COLS; col++) {
                int x = col * Maze.TILE;
                int y = row * Maze.TILE;
                char cell = maze.get(row, col);

                if (cell == '#') {
                    g.setColor(new Color(30, 70, 220));
                    g.fillRoundRect(x + 1, y + 1,
                            Maze.TILE - 2, Maze.TILE - 2, 8, 8);
                } else if (cell == '.' || cell == 'o') {
                    g.setColor(cell == '.' ? Color.WHITE : Color.ORANGE);
                    int diameter = cell == '.' ? 4 : 10;
                    g.fillOval(x + Maze.TILE / 2 - diameter / 2,
                            y + Maze.TILE / 2 - diameter / 2,
                            diameter, diameter);
                }
            }
        }
    }

    private void drawCharacters(Graphics2D graphics,
            List<? extends GameCharacter> characters, int tick) {
        for (GameCharacter character : characters) {
            character.draw(graphics, tick);
        }
    }

    private void drawInfo(Graphics2D g, ScoreManager score) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.drawString("Score: " + score.getScore(), 10, Maze.HEIGHT + 22);
        g.drawString("Lives: " + score.getLives(), 150, Maze.HEIGHT + 22);
        g.drawString("High Score: " + score.getHighScore(),280, Maze.HEIGHT + 22);

        g.setFont(new Font("Arial", Font.PLAIN, 11));
        g.drawString("Arrow Keys: Move", 10, Maze.HEIGHT + 43);
        g.drawString("Enter: Restart", 190, Maze.HEIGHT + 43);
    }

    private void drawEndScreen(Graphics2D g, ScoreManager score,
            boolean gameOver, boolean won) {
        g.setColor(new Color(0, 0, 0, 190));
        g.fillRect(0, 0, Maze.WIDTH, Maze.HEIGHT);

        String message = won ? "YOU WIN!" : "GAME OVER";
        g.setFont(new Font("Arial", Font.BOLD, 36));
        g.setColor(won ? Color.GREEN : Color.RED);
        g.drawString(message,
                (Maze.WIDTH - g.getFontMetrics().stringWidth(message)) / 2,
                Maze.HEIGHT / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.drawString("Final Score: " + score.getScore(),
                Maze.WIDTH / 2 - 60, Maze.HEIGHT / 2 + 30);
        g.drawString("Press ENTER to restart",
                Maze.WIDTH / 2 - 85, Maze.HEIGHT / 2 + 60);
    }
}
