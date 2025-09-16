import java.util.*;
public class NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain = "yes";

        System.out.println("Welcome to the Number Guessing Game!");

        while (playAgain.equalsIgnoreCase("yes")) {
            int targetNumber = random.nextInt(100) + 1;
            int attemptsLeft = 5;
            boolean isGuessed = false;

            System.out.println("\nI have picked a number between 1 and 100.");
            System.out.println("You have " + attemptsLeft + " attempts to guess it.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess = scanner.nextInt();

                if (guess == targetNumber) {
                    System.out.println("Correct! You guessed the number!");
                    score++;
                    isGuessed = true;
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                attemptsLeft--;
                if (attemptsLeft > 0) {
                    System.out.println("Attempts remaining: " + attemptsLeft);
                }
            }

            if (!isGuessed) {
                System.out.println("Out of attempts! The number was: " + targetNumber);
            }

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = scanner.next();
        }

        System.out.println("\nGame Over! Your total score: " + score);
        scanner.close();
    }
}

