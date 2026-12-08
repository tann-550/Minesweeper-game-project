export class Control {

  private void showCellChoices(JButton button, int row, int col) {
      Cell cell = action.board.grid[row][col];
      if (cell.isRevealed || action.status != Status.PLAYING) {
          return;
      }
      JPopupMenu menu = new JPopupMenu();
      JMenuItem uncover = new JMenuItem("Uncover");
      uncover.setEnabled(!cell.isFlagged);
      uncover.addActionListener(event -> {
          action.openCell(row, col);
          render();
      });

      JMenuItem flag = new JMenuItem(cell.isFlagged ? "Unflag" : "Flag");
      flag.addActionListener(event -> {
          action.toggleFlag(row, col);
          render();
      });

      menu.add(uncover);
      menu.add(flag);
      menu.show(button, 0, button.getHeight());
  }
  button.addEventListener("click", () => {
      this.showCellChoices(button, row, col);
  });
}