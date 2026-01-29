import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException{
		System.out.println("2048");

		boolean gameWon = false;
		boolean gameLost = false;
		Grid grid = new Grid();

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Shift in which direction?");
		System.out.print("Enter a key (w = Up/ a = Left / s = Down / d = Right ): ");

		while (!gameLost || !gameWon) {

			String input = scanner.nextLine();   // waits here

			System.out.println("You pressed: " + input);
			switch (input) {
        case "w": // up
				case "W":
        case "s": // down
				case "S":
        case "a": // left
				case "A":
        case "d": // right
				case "D":
					grid.handleShift(input);
					break;
				default:	// invalid input
					System.out.println("Invalid input. Please put w/a/s/d.");				
    	}
			
			gameWon = grid.find2048();
			gameLost = !grid.movesAvailable();
    }
		
		scanner.close();

		if(gameWon){
			System.out.println("Congrtulations!");
		} else if (gameLost){
			System.err.println("You Lost!");
		}
  }
}
