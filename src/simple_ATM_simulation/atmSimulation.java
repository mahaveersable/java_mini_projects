package simple_ATM_simulation;

import java.util.Scanner;

public class atmSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Parallel arrays to store account details
        int[] accountNumbers = {1001, 1002, 1003};
        int[] pins = {1234, 4321, 1111};
        double[] balances = {5000.00, 12500.50, 750.00};

        System.out.println("=== Welcome to Simple ATM ===");
        System.out.print("Enter your Account Number: ");
        int enteredAcc = scanner.nextInt();

        System.out.print("Enter your PIN: ");
        int enteredPin = scanner.nextInt();

        // Find the user in our arrays
        int userIndex = -1;
        for (int i = 0; i < accountNumbers.length; i++) {
            if (accountNumbers[i] == enteredAcc && pins[i] == enteredPin) {
                userIndex = i;
                break;
            }
        }

        // If no match was found, exit the program
        if (userIndex == -1) {
            System.out.println("\nInvalid Account Number or PIN. Access Denied.");
            scanner.close();
            return;
        }

        System.out.println("\nLogin Successful!");
        int choice;

        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your current balance is: ₹" + balances[userIndex]);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();

                    if (depositAmount > 0) {
                        balances[userIndex] += depositAmount;
                        System.out.println("Deposit successful! New balance: ₹" + balances[userIndex]);
                    } else {
                        System.out.println("Please enter a valid positive amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();

                    if (withdrawAmount <= 0) {
                        System.out.println("Please enter a valid positive amount.");
                    } else if (withdrawAmount > balances[userIndex]) {
                        System.out.println("Insufficient balance! Transaction failed.");
                    } else {
                        balances[userIndex] -= withdrawAmount;
                        System.out.println("Please collect your cash. Remaining balance: ₹" + balances[userIndex]);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Simple ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select between 1 and 4.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
