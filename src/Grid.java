import java.util.Random;

public class Grid {
	int cols = 4;
	int rows = 4;
	int cellH = 3;
	int cellW = 6;
	int[][] cells = new int[cols][rows];
	Random rgen;

	public Grid(){
		rgen = new Random();
		// Insert two cells to start the game
		addCell();
		addCell();
		// add more cells for testing
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();
		addCell();

		printGrid();
	}

	public void setCells(int[][] cells){
		this.cells = cells;
	}

	public int[][] getCells(){
		return cells;
	}

	// Print a visualisation of the grid
	private void printGrid(){
		for (int[] row : cells){
			for(int cell : row){
				System.out.printf("%5d ", cell);
			}
			System.out.println();
		}
	}

	// Generate a new numbered cell, ie.
	// Find a random empty cell and give it a new number
	private void addCell(){
		int row = rgen.nextInt(4);
		int col = rgen.nextInt(4);
		if (cells[row][col] != 0){
			addCell();
		} else {
			cells[row][col] = newNumber();
		}
	}

	private int newNumber(){
		int num;
		// float p = rgen.nextFloat();
		// num = p >= 0.9 ? 4 : 2;
		num = rgen.nextInt();
		return num;
	}

	public void handleShift(String input){
		boolean shifted = false;
		switch (input) {
			case "w": // shift up
			case "W":
				shifted = shiftUp();
				break;
			case "s": // shift down
			case "S":
				shifted = shiftDown();
				break;
			case "a": // shift left
			case "A":
				shifted = shiftLeft();
				break;
			case "d": // shift right
			case "D":
				shifted = shiftRight();
				break;
			default:	// invalid input
				System.err.println("Invalid input in handleShift().");				
		}

		if (shifted){
			addCell();
		} else {
			System.out.println("No shifts made. Please choose a different direction.");
		}

		printGrid();
	}


	private boolean shiftUp(){
		int[] markers = new int[4];
		boolean[] merged = new boolean[4];
		boolean shiftMade = false;

		for (int r = 0; r < rows; r++){
			for (int c = 0; c < cols; c++){
				if (cells[r][c] != 0){
					if (markers[c] > 0 && !merged[c] && cells[markers[c] - 1][c] == cells[r][c]){
						// Perform a "merge shift"
						cells[markers[c] - 1][c] *= 2;
						cells[r][c] = 0;
						merged[c] = true;
						shiftMade = true;
					} else { // Shift cells normally
						if (markers[c] < r){ 
							cells[markers[c]][c] = cells[r][c];
							cells[r][c] = 0;
							merged[c] = false;
							shiftMade = true;
						} // else no "shift occurs", marker is moved forward regardless
					markers[c]++;
					}
				}
			}
		}

		return shiftMade;
	}

	private boolean shiftDown(){
		int[] markers = new int[] {3, 3, 3, 3};
		boolean[] merged = new boolean[4];
		boolean shiftMade = false;

		for (int r = rows - 1; r >= 0; r--){
			for (int c = 0; c < cols; c++){
				if (cells[r][c] != 0){
					if (markers[c] < 3 && !merged[c] && cells[markers[c] + 1][c] == cells[r][c]){
						// Perform a "merge shift"
						cells[markers[c] + 1][c] *= 2;
						cells[r][c] = 0;
						merged[c] = true;
						shiftMade = true;
					} else { // Shift cells normally
						if (markers[c] > r){
							cells[markers[c]][c] = cells[r][c];
							cells[r][c] = 0;
							merged[c] = false;
							shiftMade = true;
						} // else no "shift occurs", marker is moved forward regardless
						markers[c]--;
					}
				}
			}
		}

		return shiftMade;
	}	
	
	private boolean shiftLeft(){
		int[] markers = new int[4];
		boolean[] merged = new boolean[4];
		boolean shiftMade = false;
		
		for (int c = 0; c < cols; c++){
			for (int r = 0; r < rows; r++){
				if (cells[r][c] != 0){
					if (markers[r] > 0 && !merged[r] && cells[r][markers[r] - 1] == cells[r][c]){
						// Perform a "merge shift"
						cells[r][markers[r] - 1] *= 2;
						cells[r][c] = 0;
						merged[r] = true;
						shiftMade = true;
					} else { // Shift cells normally
						if (markers[r] < c){
							System.out.println();
							cells[r][markers[r]] = cells[r][c];
							cells[r][c] = 0;
							merged[r] = false;
							shiftMade = true;
						} // else no "shift occurs", marker is moved forward regardless
						markers[r]++;
					}
				}
			}
		}

		return shiftMade;
	}

	private boolean shiftRight(){
		int[] markers = new int[] {3, 3, 3, 3};
		boolean[] merged = new boolean[4];
		boolean shiftMade = false;

		for (int c = cols - 1; c >= 0; c--){
			for (int r = 0; r < rows; r++){
				if (cells[r][c] != 0){
					if (markers[r] < 3 && !merged[r] && cells[r][markers[r] + 1] == cells[r][c]){
						// Perform a "merge shift"
						cells[r][markers[r] + 1] *= 2;
						cells[r][c] = 0;
						merged[r] = true;
						shiftMade = true;
					} else { // Shift cells normally
						if (markers[r] > c){
							cells[r][markers[r]] = cells[r][c];
							cells[r][c] = 0;
							merged[r] = false;
							shiftMade = true;
						} // else no "shift occurs", marker is moved forward regardless
						markers[r]--;
					}
				}
			}
		}
		
		return shiftMade;
	}
	
	
	public boolean movesAvailable(){
		for (int r = 0; r < rows ; r++){
			for (int c = 0; c < cols; c++){
				if (cells[r][c] == 0){
					return true;
				}
				int[] dr = {-1, 1, 0, 0};  // row offsets
				int[] dc = {0, 0, -1, 1}; // column offsets

				for (int i = 0; i < 4; i++){
					int nr = r + dr[i]; // neighbour's row position
					int nc = c + dc[i]; // neighbour's col position

					// Boundary check
					if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
							System.out.println("  Neighbour: " + cells[nr][nc]);
							if (cells[r][c] == cells[nr][nc]){
								return true;
							}
					}
				}

			}
		}	
		// else
		return false;	
	}



	public boolean find2048(){
		for (int[] row : cells){
			for(int cell : row){
				if (cell == 2048) return true;
			}
		}
		return false;
	}
  
}
