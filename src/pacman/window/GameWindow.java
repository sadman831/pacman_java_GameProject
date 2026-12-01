package pacman.window;

import pacman.game.GameController;
import javax.swing.JFrame;

public class GameWindow {

    public GameWindow() {
        JFrame frame = new JFrame("Java Pac-Man by SADMAN & FAHIM for OOP Project");
        GameController game = new GameController();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.requestFocusInWindow();
    }
}
