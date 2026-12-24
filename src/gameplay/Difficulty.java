package gameplay;

public class Difficulty {
    public String name;
    public int rows;
    public int cols;
    public int mines;

    public Difficulty(String name, int rows, int cols, int mines) {
        this.name = name;
        this.rows = rows;
        this.cols = cols;
        this.mines = mines;
    }

    public static class Easy extends Difficulty {
        public Easy() {
            super("EASY", 9, 9, 10);
        }
    }

    public static class Medium extends Difficulty {
        public Medium() {
            super("MEDIUM", 16, 16, 40);
        }
    }

    public static class Hard extends Difficulty {
        public Hard() {
            super("HARD", 16, 30, 99);
        }
    }
}