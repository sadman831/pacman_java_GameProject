package pacman.game;

import pacman.collision.CollisionManager;
import pacman.character.GameCharacter;
import pacman.ghost.Ghost;
import pacman.input.KeyboardController;
import pacman.maze.Maze;
import pacman.pacman.Pacman;
import pacman.rendering.GameRenderer;
import pacman.score.ScoreManager;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GameController extends JPanel implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Maze maze = new Maze();
    private final Pacman pacman = new Pacman();
    private final ScoreManager score = new ScoreManager();
    private final CollisionManager collisions = new CollisionManager();
    private final GameRenderer renderer = new GameRenderer();
    private final java.util.List<Ghost> ghosts = new ArrayList<>();
    private final Random random = new Random();
    private final Timer timer;

    private int tick = 0;
    private boolean gameOver = false;
    private boolean won = false;

    public GameController() {
        setPreferredSize(new Dimension(Maze.WIDTH, Maze.HEIGHT + 55));
        setBackground(Color.BLACK);
        setFocusable(true);
        createGhosts();
        new KeyboardController(this, this);

        timer = new Timer(250, this);
        timer.start();
    }

    private void createGhosts() {
        ghosts.clear();
        ghosts.add(new Ghost(9, 9, Color.RED));
        ghosts.add(new Ghost(9, 11, Color.PINK));
    }

    public void setDirection(int row, int col) {
        pacman.setNextDirection(row, col);
    }

    public void restart() {
        score.reset();
        pacman.reset();
        maze.reset();
        createGhosts();

        gameOver = false;
        won = false;
        tick = 0;

        timer.start();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver || won) {
            return;
        }

        tick++;
        int nextRow = pacman.nextRow();
        int nextCol = pacman.nextCol();

        if (maze.walkable(nextRow, nextCol)) {
            pacman.setDirection(
                    nextRow - pacman.getRow(),
                    nextCol - pacman.getCol());
        }

        nextRow = pacman.movingRow();
        nextCol = pacman.movingCol();

        if (maze.walkable(nextRow, nextCol)) {
            pacman.moveTo(nextRow, nextCol);
        }

        char cell = maze.get(pacman.getRow(), pacman.getCol());
        if (cell == '.') {
            score.addSmallDot();
            maze.eat(pacman.getRow(), pacman.getCol());
        } else if (cell == 'o') {
            score.addPowerDot();
            maze.eat(pacman.getRow(), pacman.getCol());
        }

        if (maze.getDots() == 0) {
            won = true;
            timer.stop();
        }

        if (tick % 2 == 0) {
            moveGhosts();
        }

        if (collisions.hitsCharacter(
            pacman.getRow(), pacman.getCol(), ghosts)) {
 
                score.loseLife();

            if (score.getLives() <= 0) {
                gameOver = true;
                timer.stop();
            } else {
                pacman.reset();
                for (Ghost ghost : ghosts) {
                    ghost.reset();
                }
            }
        }

        repaint();
    }

    private void moveGhosts() {
        int[][] directions = {
                {-1, 0},
                {1, 0},
                {0, -1},
                {0, 1}
        };

        for (Ghost ghost : ghosts) {
            ArrayList<int[]> options = new ArrayList<>();

            for (int[] direction : directions) {
                int row = ghost.getRow() + direction[0];
                int col = ghost.getCol() + direction[1];

                if (maze.walkable(row, col)) {
                    options.add(new int[]{row, col});
                }
            }

            if (!options.isEmpty()) {
                int[] chosen = options.get(random.nextInt(options.size()));

                if (random.nextInt(4) != 0) {
                    int bestDistance = Integer.MAX_VALUE;

                    for (int[] move : options) {
                        int distance = Math.abs(move[0] - pacman.getRow())
                                + Math.abs(move[1] - pacman.getCol());

                        if (distance < bestDistance) {
                            bestDistance = distance;
                            chosen = move;
                        }
                    }
                }

                ghost.moveTo(chosen[0], chosen[1]);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ArrayList<GameCharacter> characters = new ArrayList<>();
        characters.add(pacman);
        characters.addAll(ghosts);
        renderer.draw((Graphics2D) g, maze, characters, score,
                tick, gameOver, won);
    }
}
