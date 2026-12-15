package Simple_student_result_analyzer;
import java.util.Scanner;

public class resultAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int MAX_STUDENTS = 50;
        String[] names = new String[MAX_STUDENTS];
        int[] marks = new int[MAX_STUDENTS];
        int count = 0; // Tracks the current number of students added
        int choice;

        do {
            System.out.println("\n***** STUDENT RESULT ANALYZER *****");
            System.out.println("1. Add Student Result");
            System.out.println("2. Display All Results & Grades");
            System.out.println("3. View Class Analytics (Avg, High, Low, Pass/Fail)");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (count < MAX_STUDENTS) {
                        System.out.print("Enter student name: ");
                        names[count] = sc.nextLine();

                        System.out.print("Enter marks (0 - 100): ");
                        int score = sc.nextInt();

                        if (score >= 0 && score <= 100) {
                            marks[count] = score;
                            count++;
                            System.out.println("Result added successfully!");
                        } else {
                            System.out.println("Invalid marks! Please enter a value between 0 and 100.");
                        }
                    } else {
                        System.out.println("Database full! Cannot add more students.");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\n--- All Student Results ---");
                        System.out.printf("%-20s %-10s %-10s\n", "Name", "Marks", "Grade");
                        System.out.println("---*---*---*---*---*---*---*---*---*---*");
                        for (int i = 0; i < count; i++) {
                            char grade = calculateGrade(marks[i]);
                            System.out.printf("%-20s %-10d %-10c\n", names[i], marks[i], grade);
                        }
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("No data available to analyze.");
                    } else {
                        int sum = 0;
                        int highest = marks[0];
                        int lowest = marks[0];
                        String topper = names[0];
                        int passCount = 0;

                        for (int i = 0; i < count; i++) {
                            sum += marks[i];

                            if (marks[i] > highest) {
                                highest = marks[i];
                                topper = names[i];
                            }
                            if (marks[i] < lowest) {
                                lowest = marks[i];
                            }
                            if (marks[i] >= 40) { // Passing threshold = 40
                                passCount++;
                            }
                        }

                        double average = (double) sum / count;
                        int failCount = count - passCount;

                        System.out.println("\n--- Class Analytics ---");
                        System.out.println("Total Students : " + count);
                        System.out.printf("Class Average  : %.2f%%\n", average);
                        System.out.println("Highest Score  : " + highest + " (" + topper + ")");
                        System.out.println("Lowest Score   : " + lowest);
                        System.out.println("Passed (>=40)  : " + passCount);
                        System.out.println("Failed (<40)   : " + failCount);
                    }
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("No records to search.");
                    } else {
                        System.out.print("Enter student name to search: ");
                        String searchName = sc.nextLine();
                        boolean found = false;

                        for (int i = 0; i < count; i++) {
                            if (names[i].equalsIgnoreCase(searchName)) {
                                System.out.println("Found: " + names[i] + " | Marks: " + marks[i] + " | Grade: " + calculateGrade(marks[i]));
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Student '" + searchName + "' not found.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-5.");
            }
        } while (choice != 5);

        sc.close();
    }


    public static char calculateGrade(int mark) {
        if (mark >= 90) return 'A';
        else if (mark >= 75) return 'B';
        else if (mark >= 60) return 'C';
        else if (mark >= 40) return 'D';
        else return 'F';
    }
}
