package gui;

import gameplay.Action;
import gameplay.Control;
import gameplay.Difficulty;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    public static final int WIDTH = 1080;
    public static final int HEIGHT = 720;
    public static final int MAX_LIVES = 3;

    public enum GameState { MENU, PLAYING }

    private final Action game;
    private final Control control;

    private GameState currentState = GameState.MENU;

    // 0 = classc, 1 = prac, 2 = timed, 3 = shield
    private Difficulty difficulty = new Difficulty.Easy();
    private int gameModeNumber = 0;
    private String modeName = "CLASSIC";

    // Lives counter for SHIELD mode
    private int lives = MAX_LIVES;

    //Countdown for time mode
    private final Timer timer;
    private int timeLeft = 90;
    private boolean timedOut = false;

    public GamePanel(Action game) {
        this.game = game;
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Theme.BACKGROUND_TOP);
        this.setLayout(null);

        this.control = new Control(game, this);
        this.addMouseListener(this.control);
        this.game.setControl(this.control);

        this.timer = new Timer(1000, e -> tickTimer());
    }

    public void resetGame() {
        this.timedOut = false;
        this.timeLeft = getTimeLimit(this.difficulty);
        this.lives = MAX_LIVES;
        this.currentState = GameState.PLAYING;
        this.game.startNewGame(this.difficulty);

        if (this.gameModeNumber == 2) {
            this.timer.start();
        } else {
            this.timer.stop();
        }
        repaint();
    }

    public void returnToMenu() {
        this.timer.stop();
        this.timedOut = false;
        this.currentState = GameState.MENU;
        repaint();
    }

    public void cycleDifficulty() {
        if ("EASY".equals(this.difficulty.name)) {
            this.difficulty = new Difficulty.Medium();
        } else if ("MEDIUM".equals(this.difficulty.name)) {
            this.difficulty = new Difficulty.Hard();
        } else {
            this.difficulty = new Difficulty.Easy();
        }
    }

    public void cycleMode() {
        if (this.gameModeNumber == 0) {
            this.gameModeNumber = 1;
            this.modeName = "PRACTICE";
        } else if (this.gameModeNumber == 1) {
            this.gameModeNumber = 2;
            this.modeName = "TIMED";
        } else if (this.gameModeNumber == 2) {
            this.gameModeNumber = 3;
            this.modeName = "SHIELD";
        } else {
            this.gameModeNumber = 0;
            this.modeName = "CLASSIC";
        }
    }

    public int loseLife() {
        if (this.lives > 0) {
            this.lives--;
        }
        return this.lives;
    }

    public void onGameUpdated() {
        if (!"PLAYING".equals(this.game.status)) {
            this.timer.stop();
        }
        repaint();
    }

    private void tickTimer() {
        if (this.currentState != GameState.PLAYING || this.gameModeNumber != 2) {
            return;
        }
        if (!"PLAYING".equals(this.game.status) || this.game.board.firstClick) {
            return;
        }

        this.timeLeft--;
        if (this.timeLeft <= 0) {
            this.timeLeft = 0;
            this.timedOut = true;
            this.timer.stop();
            this.game.status = "LOST";
        }
        repaint();
    }

    private int getTimeLimit(Difficulty diff) {
        if ("EASY".equals(diff.name)) {
            return 90;
        }
        if ("MEDIUM".equals(diff.name)) {
            return 240;
        }
        return 480;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        GameUI.draw((Graphics2D) g, this);
    }

    public Action getGame() { return this.game; }
    public GameState getCurrentState() { return this.currentState; }
    public String getDifficultyName() { return this.difficulty.name; }
    public int getGameModeNumber() { return this.gameModeNumber; }
    public String getModeName() { return this.modeName; }
    public int getLives() { return this.lives; }
    public int getTimeLeft() { return this.timeLeft; }
    public boolean isTimedOut() { return this.timedOut; }
}