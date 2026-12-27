# 💣 Project: Minesweeper with Undo Feature (Minesweeper DSA)

A mouse-only Minesweeper game built with **Java Swing** and **Graphics2D** for **Data Structure and Algorithm (IT013IU)** at **International University – VNU-HCM**. Features custom generic **Queue** and **Stack** classes, iterative **BFS** flood-fill, and **Command** / **Strategy** design patterns.

---

## 🚀 Deployment & Execution

### **Environment Prerequisites**

- **Java Development Kit (JDK) 8 or higher** (verified on **JDK 21**).
- **No external dependencies:** Uses standard Java SE libraries only.

### **Directory Requirements**

- All visuals are drawn with `Graphics2D`—no external asset folders (`sfx/`, `images/`) needed.
- Contains **12 `.java` files** under `src/` and **`run.bat`** in the project root folder.

### **Execution Procedures**

#### **Method 1: One-Click Run (Windows)**

1. Double-click **`MinesweeperDSA.bat`** in the project root folder (requires JDK 8+ in `PATH`).
2. It compiles `src/main.java` (and its packages) into `out/` and launches the game automatically using:

```bat
javac -d out -sourcepath src src\main.java
java -cp out main
```

#### **Method 2: Run in an IDE**

- **IntelliJ IDEA:** Open `minesweeper-dsa/`, mark `src/` as **Sources Root** (*right-click `src` → Mark Directory as → Sources Root*, if prompted), then run `src/main.java`.
- **VS Code:** Install the **Extension Pack for Java**, open `minesweeper-dsa/`, and run `src/main.java`.

#### **Method 3: Run from the Terminal (macOS / Linux / Windows)**

From the project root directory (containing `src/`):

1. **Create `out/` (if it doesn't exist) and compile:**

```bash
mkdir -p out
javac -d out -sourcepath src src/main.java
```

2. **Run:**

```bash
java -cp out main
```

## 🎮 Gameplay Mechanics & Logic

### **Primary Objective**

Reveal all safe (non-mine) cells without hitting an unshielded mine or running out of time. Numbers (`1–8`) count adjacent mines; zero-valued cells flood-open empty regions via BFS.

### **Game Modes**

- **CLASSIC (Mode 0):** Standard rules—no timer, no Undo/Redo, instant loss on a mine.
- **PRACTICE (Mode 1):** Enables two-stack **`UNDO (n)`** / **`REDO (n)`**; reverses full BFS cascades atomically and can undo mine hits.
- **TIMED (Mode 2):** 1-second `javax.swing.Timer` countdown starting after the first click (red at `≤ 10s`; **`TIME'S UP!`** at `0s`).
- **SHIELD (Mode 3):** **3 lives** (`MAX_LIVES = 3`); the first two mine hits are auto-flagged and locked **orange**, and the third ends the game (**`OUT OF LIVES!`**).

### **Difficulty Configurations**

| Difficulty | Grid (`R × C`) | Total Cells (`N`) | Mines (`M`) | Mine Density | Cell Size | `TIMED` Limit |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **EASY** (`Difficulty.Easy`) | 9 × 9 | 81 | 10 | 12.3% | 46 px | 90 s |
| **MEDIUM** (`Difficulty.Medium`) | 16 × 16 | 256 | 40 | 15.6% | 35 px | 240 s |
| **HARD** (`Difficulty.Hard`) | 16 × 30 | 480 | 99 | 20.6% | 24 px | 480 s |

### **Safe First-Click Initialization**

Mines are placed lazily on the first left-click outside its `3 × 3` neighborhood (`|Δrow| ≤ 1`, `|Δcol| ≤ 1`), guaranteeing a safe opening with `nearMines == 0` and an immediate BFS reveal.

---

## 🖱️ Input Mapping

Mouse-only interface handled by `gameplay.Control` (`MouseAdapter`).

### **Menu Controls**

- **Left-Click `START GAME`:** Launch with selected difficulty and mode.
- **Left-Click `DIFFICULTY`:** Cycle `EASY → MEDIUM → HARD`.
- **Left-Click `MODE`:** Cycle `CLASSIC → PRACTICE → TIMED → SHIELD`.
- **Left-Click `QUIT`:** Exit the application.

### **In-Game Controls**

- **Open Cell:** Left-click a hidden, unflagged cell.
- **Flag / Unflag Cell:** Right-click a hidden cell.
- **Restart Current Setup:** Click **`NEW GAME`** in the sidebar.
- **Return to Menu:** Click **`MENU`** in the sidebar.
- **Undo / Redo (`PRACTICE` Mode Only):** Click **`UNDO (n)`** / **`REDO (n)`** in the sidebar.

---

## 🧠 Data Structures & Complexity Analysis

Written from scratch in `dsa` (no `java.util.Queue` or `java.util.Stack`).

- **`Cell[][]` Grid:** Implicit 8-connected graph with `O(1)` cell lookup.
- **`dsa.Queue<T>` (FIFO):** `HashMap<Integer, T>` with `head`/`tail` pointers—avoids `ArrayList.remove(0)` shifting and frees dequeued entries.
- **`dsa.Stack<T>` (LIFO):** `ArrayList<T>` operating at `size() - 1` (no element shifting).
- **BFS Flood-Fill (`Board.revealCell`):** Iterative expansion using `Queue<Cell>` to avoid `StackOverflowError`; marks `isRevealed = true` before enqueueing and stops at numbered cells.
- **Two-Stack Undo/Redo (`Action` + `Command`):** `OpenCell` saves revealed cells for one-step undo, `FlagCell` is self-inverse, invalid moves are ignored, and new moves clear `redoStack`.

| Operation | Time | Space (aux) |
| :--- | :---: | :---: |
| `Queue.enqueue()` / `dequeue()` | `O(1)` avg | `O(1)`* |
| `Stack.push()` / `pop()` / `peek()` | `O(1)` amort. / `O(1)` worst | `O(1)`* |
| `Board.createGrid()` | `O(N)` | `O(N)` |
| `Board.countNearMines()` / `checkWin()` / `getRemainingMines()` | `O(N)` | `O(1)` |
| `Board.placeMines()` (rejection sampling) | `O(M)` expected* | `O(1)` |
| `Board.revealCell()` (BFS) | `O(1)` best / `O(N)` worst | `O(N)` worst |
| `Board.getNeighbors()` / `toggleFlag()` | `O(1)` | `O(1)` |
| `Action.undo()` / `redo()` | `O(k)` / `O(N)` worst | `O(1)` / `O(N)` |

*\*`N = R × C`, `M = mines`, `k = cells opened in one move`. Total Queue/Stack space is `O(n)` / `O(K)`. `placeMines()` has an unbounded worst case at very high density.*

---

## 🛠️ System Architecture

- **Graphics:** Event-driven `Graphics2D` canvas (`1080 × 720`, anti-aliased) with a 1 s `javax.swing.Timer` for `TIMED` mode.
- **Scaling & Input:** `GameUI` dynamically scales tiles (`46 / 35 / 24 px`) and shares bounds with `Control` for `O(1)` click-to-cell mapping.
- **Design Patterns:** **Command** (`Command`, `Action`), **Strategy** (`Difficulty`), and MVC-inspired separation (`model` has no Swing/AWT imports).
- **Theme:** Centralized palette and `O(1)` color lookups in `gui.Theme`.

### **Project Structure**

```text
minesweeper-dsa/
└── src/
    ├── main.java              # Launches JFrame & GamePanel on Swing EDT
    ├── dsa/                   # Custom data structures
    │   ├── Queue.java         # HashMap FIFO queue (BFS)
    │   └── Stack.java         # ArrayList LIFO stack (Undo/Redo)
    ├── model/                 # Pure rules & data (no Swing/AWT)
    │   ├── Board.java         # Grid, placeMines, BFS reveal, checkWin
    │   ├── Cell.java          # Cell state & flags
    │   └── Command.java       # OpenCell & FlagCell commands
    ├── gameplay/              # State coordination & input
    │   ├── Action.java        # Command invoker & Undo/Redo stacks
    │   ├── Difficulty.java    # Easy / Medium / Hard presets
    │   └── Control.java       # Mouse input & Shield interception
    └── gui/                   # Swing & Graphics2D UI
        ├── GamePanel.java     # GameState, mode, lives & Timer
        ├── GameUI.java        # Rendering & dynamic grid scaling
        └── Theme.java         # Colors & lookup helpers
```

---

## 🔮 Future Improvements

- Replace rejection sampling in `placeMines()` with a partial **Fisher-Yates shuffle** (`O(N)` worst case).
- Track `revealedSafeCells` and `flaggedCount` for `O(1)` `checkWin()` and `getRemainingMines()`.
- Swap `Queue`'s `HashMap` for a **circular array buffer** to remove hashing overhead.
- Add middle-click chording, keyboard shortcuts, sound effects, a leaderboard, and an AI hint solver.

---

## 👥 Team Contributions

*IT013IU – Data Structure and Algorithm | Instructor: Dr. Tran Thanh Tung*

| No. | Full Name | Student ID | Key Responsibilities & Deliverables
| :-: | :--- | :---: | :--- |
| 1 | Trần Nguyễn Thành An | ITCSIU25001 | Custom DSA classes (`Queue`, `Stack`), core model (`Board`, `Cell`, `Command`), `Action`/`Difficulty` logic, core gameplay mechanics, and presentation slides
| 2 | Phan Hoàng An | ITCSIU25002 | Project architecture documentation (`Project Structure.txt`), early web prototype & assets, and report compilation
| 3 | Phan Trần Nguyên Khang | ITCSIU25021 | Visual theme support and gameplay testing
| 4 | Nguyễn Khả Toàn Tấn | ITCSIU25046 | Graphical user interface (`gui.GamePanel`, `gui.GameUI`), mouse input handling (`gameplay.Control`), Java migration, refactoring, and UI refinements
