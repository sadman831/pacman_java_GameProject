package pacman.input;

import pacman.game.GameController;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class KeyboardController {

    public KeyboardController(JPanel panel, GameController game) {
        bind(panel, game, "UP", -1, 0);
        bind(panel, game, "DOWN", 1, 0);
        bind(panel, game, "LEFT", 0, -1);
        bind(panel, game, "RIGHT", 0, 1);

        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW
            
        ).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "restart");
        panel.getActionMap().put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.restart();
            }
        });
    }

    private void bind(JPanel panel, GameController game, String key, int row, int col) {
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(key), key);
        panel.getActionMap().put(key, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.setDirection(row, col);
            }
        });
    }
}
