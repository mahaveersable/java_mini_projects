//this is a simple to do list mini project
package toDolist;
import java.util.Scanner;

public class toDolist {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] tasks = new String[10]; // Fixed capacity of 10 tasks
        int taskCount = 0;
        boolean running = true;

        while (running) {
            System.out.println("\n--- TO-DO LIST MENU ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the leftover newline

            switch (choice) {
                case 1:
                    if (taskCount < tasks.length) {
                        System.out.print("Enter task description: ");
                        tasks[taskCount] = scanner.nextLine();
                        taskCount++;
                        System.out.println("Task added.");
                    } else {
                        System.out.println("To-do list is full.");
                    }
                    break;

                case 2:
                    if (taskCount == 0) {
                        System.out.println("No tasks in the list.");
                    } else {
                        System.out.println("\nYour Tasks:");
                        for (int i = 0; i < taskCount; i++) {
                            System.out.println((i + 1) + ". " + tasks[i]);
                        }
                    }
                    break;

                case 3:
                    if (taskCount == 0) {
                        System.out.println("No tasks to delete.");
                    } else {
                        System.out.print("Enter task number to delete: ");
                        int deleteIndex = scanner.nextInt() - 1;
                        scanner.nextLine(); // Clear the leftover newline

                        if (deleteIndex >= 0 && deleteIndex < taskCount) {
                            // Shift remaining tasks left to fill the gap
                            for (int i = deleteIndex; i < taskCount - 1; i++) {
                                tasks[i] = tasks[i + 1];
                            }
                            tasks[taskCount - 1] = null;
                            taskCount--;
                            System.out.println("Task deleted.");
                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting To-Do List. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1 to 4.");
                    break;
            }
        }

        scanner.close();
    }
}
