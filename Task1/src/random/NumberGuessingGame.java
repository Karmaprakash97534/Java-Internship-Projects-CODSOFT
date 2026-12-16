package random;


import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsWon = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        do {
            int number = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and 100");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {

                    System.out.println("Congratulations! Correct guess!");
                    System.out.println("Attempts used: " + attempts);

                    guessedCorrectly = true;
                    roundsWon++;

                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;

                    System.out.println("You earned " + points + " points!");
                    break;

                } else if (guess > number) {

                    System.out.println("Too high! Try again.");

                } else {

                    System.out.println("Too low! Try again.");
                }

                System.out.println("Remaining attempts: "
                        + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame over!");
                System.out.println("Correct number was: " + number);
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n========== FINAL SCORE ==========");
        System.out.println("Rounds won: " + roundsWon);
        System.out.println("Total score: " + totalScore);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}
