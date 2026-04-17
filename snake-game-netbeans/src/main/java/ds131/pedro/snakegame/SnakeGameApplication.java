package ds131.pedro.snakegame;

import javax.swing.SwingUtilities;

public class SnakeGameApplication {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameFrame frame = new GameFrame();
            frame.setVisible(true);
        });
    }
}
