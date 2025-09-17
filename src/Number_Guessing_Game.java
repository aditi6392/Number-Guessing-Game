import java.util.Random;
import java.util.Scanner;

public class Number_Guessing_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();

        int level = 1;
        boolean playAgain = true;

        while (playAgain) {

            int maxRange = 0;
            if (level == 1) maxRange = 50;
            else if (level == 2) maxRange = 100;
            else if (level == 3) maxRange = 500;
            else {
                System.out.println("All levels completed 🎉");
                break;
            }

            // generate random number for this level
            int numberToGuess = ran.nextInt(maxRange) + 1;
            int guess = 0;
            int attempt = 0;

            System.out.println("\n===== LEVEL " + level + " =====");
            System.out.println("Guess the number between 1 and " + maxRange);

            // guessing loop
            while (guess != numberToGuess) {
                System.out.print("Enter guess: ");
                guess = sc.nextInt();
                attempt++;

                if (guess < numberToGuess) {
                    System.out.println("Too low!");
                } else if (guess > numberToGuess) {
                    System.out.println("Too high!");
                } else {
                    System.out.println(" Correct! You guessed in " + attempt + " attempts.");
                }
            }

            // move to next level
            level++;

            // ask user if they want to continue
            System.out.print("Do you want to continue to the next level? (yes/no): ");
            String choice = sc.next().toLowerCase();
            if (!choice.equals("yes")) {
                playAgain = false;
            }
        }

        sc.close();
        System.out.println("\nThanks for playing ");
    }
}
