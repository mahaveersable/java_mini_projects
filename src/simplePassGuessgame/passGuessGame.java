package simplePassGuessgame;
import java.util.Scanner;

public class passGuessGame{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 4 digit secret code stored
        int[] secretCode = {4, 7, 2, 9};
        int[] userGuess = new int[4];

        int maxAttempts = 5;
        int attempts = 0;
        boolean isUnlocked = false;

        System.out.println("=== 4-DIGIT SECRET SAFE ===");
        System.out.println("Crack the 4-digit code! You have " + maxAttempts + " attempts.");

        while (attempts < maxAttempts) {
            attempts++;
            int correctPositions = 0;

            System.out.println("\nAttempt " + attempts + " of " + maxAttempts);
            System.out.print("Enter 4 digits separated by spaces (e.g., 1 2 3 4): ");

            // Read the 4 guessed digits into the array
            for (int i = 0; i < 4; i++) {
                userGuess[i] = scanner.nextInt();
            }

            // Compare each digit with the secret code
            for (int i = 0; i < 4; i++) {
                if (userGuess[i] == secretCode[i]) {
                    correctPositions++;
                }
            }

            // Check if all 4 digits match
            if (correctPositions == 4) {
                isUnlocked = true;
                break;
            } else {
                System.out.println("Hint: " + correctPositions + " out of 4 digits are in the exact right position.");
            }
        }

        // Final result
        if (isUnlocked) {
            System.out.println("\nACCESS GRANTED! You unlocked the safe in " + attempts + " attempt(s).");
        } else {
            System.out.println("\nALARM TRIGGERED! Out of sorry your attempts are over .");
            System.out.print("The secret code was: ");
            for (int digit : secretCode) {
                System.out.print(digit + " ");
            }
        }

        scanner.close();
    }
}
