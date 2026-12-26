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
    private final JButton undo = new JButton("Undo");
    private final JButton redo = new JButton("Redo");

    public GamePanel(Action game) {
        super(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setBackground(Theme.BACKGROUND);

        Control control = new Control(game, this);
        grid = new GameUI(control);
        JButton restart = new JButton("New game");
        restart.addActionListener(e -> game.startNewGame());
        Theme.styleButton(restart);
        status.setFont(Theme.STATUS_FONT);

        undo.addActionListener(e -> game.undo());
        redo.addActionListener(e -> game.redo());
        Theme.styleButton(undo);
        Theme.styleButton(redo);

        JPanel history = new JPanel();
        history.setOpaque(false);
        history.add(undo);
        history.add(redo);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(status, BorderLayout.WEST);
        header.add(restart, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        add(history, BorderLayout.SOUTH);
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
        status.setForeground(Theme.statusColor(game.status));
        undo.setEnabled(!game.undoStack.isEmpty());
        redo.setEnabled(!game.redoStack.isEmpty());
        grid.render(game.board, playing);
    }
}