import java.util.Scanner;
import java.util.Random;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        int maxAttempts = 5;  
        int score = 0;
        boolean playAgain = true;
        while (playAgain) {
            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("I have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = in.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    score++;
                    guessed = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low. Try again.");
                } else {
                    System.out.println("Too high. Try again.");
                }
            }
            if (!guessed) {
                System.out.println("You are out of attempts. The number was: " + number);
            }
            System.out.println("Your current score: " + score);
            System.out.print("Do you want to play again? (yes/no): ");
            String choice = in.next().toLowerCase();
            playAgain = choice.equals("yes");
        }
        System.out.println("Game over. Your final score: " + score);
        in.close();
    }
}