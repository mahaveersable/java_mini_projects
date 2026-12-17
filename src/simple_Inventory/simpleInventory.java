package simple_Inventory;

import java.util.Scanner;

public class simpleInventory {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String[] items = {"Rice (1kg)", "Wheat Flour (1kg)", "Milk (1L)", "Eggs (6 pcs)", "Cooking Oil (1L)"};
        double[] prices = {60.0, 45.0, 54.0, 42.0, 140.0};
        int[] stock = {20, 15, 25, 30, 10};


        int[] cartQuantity = new int[items.length];

        int choice;

        do {
            System.out.println("\n=== GROCERY BILLING & INVENTORY SYSTEM ===");
            System.out.println("1. View Store Inventory");
            System.out.println("2. Add Item to Bill");
            System.out.println("3. Generate Final Bill & Checkout");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:

                    System.out.println("\n--- CURRENT INVENTORY ---");
                    System.out.printf("%-5s %-20s %-10s %-10s\n", "Code", "Item Name", "Price(₹)", "Stock");
                    for (int i = 0; i < items.length; i++) {
                        System.out.printf("%-5d %-20s %-10.2f %-10d\n", (i + 1), items[i], prices[i], stock[i]);
                    }
                    break;

                case 2:
                    // Show quick list and ask for item code
                    System.out.print("Enter Item Code (1 to " + items.length + "): ");
                    int itemCode = scanner.nextInt();

                    // Validate array index bounds
                    if (itemCode < 1 || itemCode > items.length) {
                        System.out.println("Invalid item code! Please try again.");
                        break;
                    }

                    int index = itemCode - 1;
                    System.out.print("Enter quantity for " + items[index] + ": ");
                    int qty = scanner.nextInt();

                    // Check stock availability
                    if (qty <= 0) {
                        System.out.println("Quantity must be greater than zero.");
                    } else if (qty > stock[index]) {
                        System.out.println("Insufficient stock! Only " + stock[index] + " available.");
                    } else {

                        cartQuantity[index] += qty;
                        stock[index] -= qty;
                        System.out.println(qty + " x " + items[index] + " added to your bill.");
                    }
                    break;

                case 3:
                    // Print receipt and reset cart
                    System.out.println("\n================ FINAL RECEIPT ================");
                    System.out.printf("%-20s %-8s %-10s %-10s\n", "Item", "Qty", "Price(₹)", "Total(₹)");
                    System.out.println("-----------------------------------------------");

                    double grandTotal = 0;
                    boolean isEmpty = true;

                    for (int i = 0; i < items.length; i++) {
                        if (cartQuantity[i] > 0) {
                            isEmpty = false;
                            double itemTotal = cartQuantity[i] * prices[i];
                            grandTotal += itemTotal;
                            System.out.printf("%-20s %-8d %-10.2f %-10.2f\n", items[i], cartQuantity[i], prices[i], itemTotal);


                            cartQuantity[i] = 0;
                        }
                    }

                    if (isEmpty) {
                        System.out.println("Your cart is empty!");
                    } else {
                        System.out.println("-----------------------------------------------");
                        System.out.printf("GRAND TOTAL: ₹%.2f\n", grandTotal);
                    }
                    System.out.println("===============================================");
                    break;

                case 4:
                    System.out.println("Exiting system. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
