package gui;

import gameplay.Action;
import gameplay.Control;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private final JLabel status = new JLabel();
    private final GameUI grid;

    public GamePanel(Action game) {
        super(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        Control control = new Control(game, this);
        grid = new GameUI(control);
        JButton restart = new JButton("New game");
        restart.addActionListener(e -> game.startNewGame());

        JPanel header = new JPanel(new BorderLayout());
        header.add(status, BorderLayout.WEST);
        header.add(restart, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        game.setControl(control);
    }

    public void render(Action game) {
        boolean playing = "PLAYING".equals(game.status);
        if (playing) {
            status.setText(game.getRemainingMines() + " Mines left");
        } else if ("WON".equals(game.status)) {
            status.setText("You won!");
        } else {
            status.setText("You hit a mine!");
        }
        grid.render(game.board, playing);
    }
}