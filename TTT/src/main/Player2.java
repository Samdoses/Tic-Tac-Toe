package main;

import java.util.Scanner;

public class Player2 implements Playable {
	
	Grid grid;
	int gridSize;
	
	public Player2(Grid grid, int gridSize) {
		this.grid = grid;
		this.gridSize = gridSize;
	}

	public void selectCell() {
		Scanner sc = new Scanner(System.in);

		int row = TUI.readInt(sc, "Enter row");
		int collumn = TUI.readInt(sc, "Enter collumn");

		grid.selectCell(row, collumn, grid.getOpponent());
	}

}
