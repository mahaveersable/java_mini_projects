package simple_BMI_Calculator;

import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BMI Calculator ===");

        // 1. Get user input
        System.out.print("Enter your weight in kilograms (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Enter your height in meters (m) [e.g., 1.75]: ");
        double height = scanner.nextDouble();

        // 2. Validate input to prevent division by zero or negative numbers
        if (weight <= 0 || height <= 0) {
            System.out.println("Error: Weight and height must be greater than zero.");
        } else {
            // 3. Calculate BMI: weight / (height * height)
            double bmi = weight / (height * height);

            // 4. Display formatted result (rounded to 2 decimal places)
            System.out.printf("\nYour BMI is: %.2f\n", bmi);

            // 5. Determine and print BMI category
            System.out.print("Category: ");
            if (bmi < 18.5) {
                System.out.println("Underweight");
            } else if (bmi < 25.0) {
                System.out.println("Normal weight");
            } else if (bmi < 30.0) {
                System.out.println("Overweight");
            } else {
                System.out.println("Obese");
            }
        }

        scanner.close();
    }
}