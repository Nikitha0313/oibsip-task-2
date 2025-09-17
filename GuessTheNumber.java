import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int rounds = 3;  // Number of rounds you want to play

        System.out.println("🎯 Welcome to Guess the Number Game!");
        System.out.println("You will play " + rounds + " rounds. Try to guess the number between 1 and 100!");

        for (int round = 1; round <= rounds; round++) {
            int numberToGuess = random.nextInt(100) + 1; // generates number 1–100
            int attemptsAllowed = 7; // Max attempts per round
            int attemptsUsed = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + round + " begins!");
            System.out.println("You have " + attemptsAllowed + " attempts to guess the number.");

            while (attemptsUsed < attemptsAllowed) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attemptsUsed++;

                if (userGuess == numberToGuess) {
                    System.out.println("🎉 Correct! You guessed the number in " + attemptsUsed + " attempts.");
                    int pointsEarned = (attemptsAllowed - attemptsUsed + 1) * 10; // Higher points for fewer attempts
                    System.out.println("✅ Points earned this round: " + pointsEarned);
                    totalScore += pointsEarned;
                    guessedCorrectly = true;
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("📉 Too low! Try again.");
                } else {
                    System.out.println("📈 Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Out of attempts! The correct number was " + numberToGuess);
            }
        }

        System.out.println("\n🏆 Game Over! Your total score is: " + totalScore);
        sc.close();
    }
}
