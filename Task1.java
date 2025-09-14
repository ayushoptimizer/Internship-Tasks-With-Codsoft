package newPackage;
import java.util.Random;
import java.util.Scanner;

public class Task1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		System.out.println("Welcpme to the number guessing game-:");
		System.out.println("Enter The number of rounds you want to play");
		int rounds = sc.nextInt();
		int totalScore = 0;
		for(int r=1;r<=rounds;r++) {
			System.out.println("-----Round"+ r +"----");
			int number = rand.nextInt(100)+1;
			int attempts=0;
			int maxAttempts=7;
			boolean guessed=false;
			while(attempts<maxAttempts) {
				System.out.println("Enter your guess(1-100)");
				int guess=sc.nextInt();
				attempts++;
				if(guess==number) {
					System.out.println("Correct! The number was"+number);
					int score=Math.max(0,10-attempts);
					System.out.println("You scored-: "+score+"points this round");
					totalScore+=score;
					guessed=true;
					break;
				}
				else if(guess>number) {
					System.out.println("Too high! Try again!");
				}
				else {
					System.out.println("Too low! Try again!");
				}
			}
			if(!guessed) {
				System.out.println("Out of attempts! The correct number was "+ number);
			}
		}
		System.out.println("The game is over!");
		System.out.println("Your Total Score after"+rounds+"rounds(s): "+ totalScore);
		sc.close();
	}
}
