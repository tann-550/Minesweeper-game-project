import gameplay.Action;
import gameplay.Difficulty;
import gui.GamePanel;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Minesweeper DSA");
            Action game = new Action(new Difficulty.Easy());
            GamePanel gp = new GamePanel(game);

            window.add(gp);
            window.pack();
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setResizable(false);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            gp.requestFocusInWindow();
        });
    }
}