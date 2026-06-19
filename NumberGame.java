import java.util.Scanner;
import java.util.Random;

public class NumberGame {

    // Method to handle a single round of the game
    public static int playRound(int roundNumber, Scanner scanner) {
        System.out.println("\n================ ROUND " + roundNumber + " ================");
        
        // 1. Generate a random number between 1 and 100
        Random random = new Random();
        int secretNumber = random.nextInt(100) + 1; // nextInt(100) gives 0-99, so we add 1
        
        // 5. Limit the number of attempts (Max 7 attempts)
        int maxAttempts = 7;
        int attemptsTaken = 0;
        int pointsWon = 0;
        
        System.out.println("I have generated a secret number between 1 and 100.");
        System.out.println("Can you guess it? You have exactly " + maxAttempts + " attempts!");
        
        // 4. Loop to repeat steps until correct or attempts run out
        while (attemptsTaken < maxAttempts) {
            System.out.print("\nAttempt " + (attemptsTaken + 1) + "/" + maxAttempts + " | Enter your guess: ");
            
            // Input validation to make sure the user enters an integer
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a valid whole number.");
                scanner.next(); // Clear the invalid input
                continue;
            }
            
            // 2. Prompt the user to enter their guess
            int guess = scanner.nextInt();
            attemptsTaken++;
            
            // 3. Compare guess with the secret number and provide feedback
            if (guess == secretNumber) {
                System.out.println("🎉 CONGRATULATIONS! You guessed the correct number in " + attemptsTaken + " attempts!");
                // 7. Score calculation logic
                pointsWon = (maxAttempts - attemptsTaken + 1) * 10;
                return pointsWon;
            } else if (guess > secretNumber) {
                System.out.println("Too High! Try a smaller number.");
            } else {
                System.out.println("Too Low! Try a larger number.");
            }
        }
        
        System.out.println("\n💥 Game Over for this round! You've run out of attempts.");
        System.out.println("The secret number was: " + secretNumber);
        return 0; // 0 points if they fail to guess it
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Ultimate Java Number Guessing Game!");
        
        int totalScore = 0;
        int roundsWon = 0;
        int roundCounter = 1;
        
        // 6. Loop for multiple rounds
        while (true) {
            int points = playRound(roundCounter, scanner);
            
            totalScore += points;
            if (points > 0) {
                roundsWon++;
            }
            
            System.out.println("\n--- Current Stats: Rounds Won: " + roundsWon + " | Total Score: " + totalScore + " points ---");
            
            // Ask user if they want to play another round
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String playAgain = scanner.next().trim().toLowerCase();
            
            if (!playAgain.equals("yes") && !playAgain.equals("y")) {
                break;
            }
            
            roundCounter++;
        }
        
        // Final Scoreboard Display
        System.out.println("\n================ FINAL GAME OVER ================");
        System.out.println("Total Rounds Played: " + roundCounter);
        System.out.println("Total Rounds Won   : " + roundsWon);
        System.out.println("Your Final Score   : " + totalScore + " Points");
        System.out.println("Thank you for playing! Keep coding in Java!");
        
        scanner.close(); // Close the resource scanner securely
    }
}