package Week4;

// Import the Scanner class for user input.
import java.util.Scanner;

// This program demonstrates the while loop using a number guessing game.
// The loop continues until the user guesses the correct number.
public class GuessingGame {

    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        // Generate a random number between 1 and 100.
        int secretNumber = (int) (Math.random() * 100) + 1;

        // Initialize to 0 so the loop condition is initially true.
        int guess = 0;

        // Counter to track the number of attempts.
        int attempts = 0;

        // Display welcome message.
        System.out.println("========================================");
        System.out.println(" NUMBER GUESSING GAME");
        System.out.println("========================================");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Can you guess it?\n");

        // Continue until the guess matches the secret number.
        while (guess != secretNumber) {

            attempts++;

            System.out.print("Attempt " + attempts + " - Enter your guess: ");
            guess = scanner.nextInt();

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.\n");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.\n");
            } else {
                System.out.println("\nCongratulations! You guessed it!");
                System.out.println("The number was: " + secretNumber);
                System.out.println("You took " + attempts + " attempt(s).");
            }
        }

        // Close the scanner to free resources.
        scanner.close();
    }
}

