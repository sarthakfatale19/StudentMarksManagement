import java.util.Scanner;

public class StudentMarksManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        boolean[] isFilled = new boolean[n]; // To track filled entries

        int choice;

        do {
            System.out.println("\n===== STUDENT MARKS MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Marks");
            System.out.println("2. Display Marks");
            System.out.println("3. Highest Mark");
            System.out.println("4. Lowest Mark");
            System.out.println("5. Average Mark");
            System.out.println("6. Search a Mark");
            System.out.println("7. Update Mark");
            System.out.println("8. Delete Mark");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter student roll number (1 to " + n + "): ");
                    int roll = sc.nextInt();
                    if (roll < 1 || roll > n) {
                        System.out.println("Invalid roll number!");
                        break;
                    }
                    System.out.print("Enter marks: ");
                    marks[roll - 1] = sc.nextInt();
                    isFilled[roll - 1] = true;
                    System.out.println("Marks added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Student Marks ---");
                    for (int i = 0; i < n; i++) {
                        if (isFilled[i])
                            System.out.println("Roll " + (i + 1) + ": " + marks[i]);
                        else
                            System.out.println("Roll " + (i + 1) + ": Not Entered");
                    }
                    break;

                case 3:
                    int highest = Integer.MIN_VALUE;
                    for (int i = 0; i < n; i++) {
                        if (isFilled[i] && marks[i] > highest)
                            highest = marks[i];
                    }
                    System.out.println("Highest Mark: " + highest);
                    break;

                case 4:
                    int lowest = Integer.MAX_VALUE;
                    for (int i = 0; i < n; i++) {
                        if (isFilled[i] && marks[i] < lowest)
                            lowest = marks[i];
                    }
                    System.out.println("Lowest Mark: " + lowest);
                    break;

                case 5:
                    int sum = 0, count = 0;
                    for (int i = 0; i < n; i++) {
                        if (isFilled[i]) {
                            sum += marks[i];
                            count++;
                        }
                    }
                    if (count == 0) {
                        System.out.println("No marks entered.");
                    } else {
                        System.out.println("Average Mark: " + (sum / (double) count));
                    }
                    break;

                case 6:
                    System.out.print("Enter mark to search: ");
                    int key = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (isFilled[i] && marks[i] == key) {
                            System.out.println("Mark found at roll " + (i + 1));
                            found = true;
                        }
                    }
                    if (!found)
                        System.out.println("Mark not found!");
                    break;

                case 7:
                    System.out.print("Enter roll number to update: ");
                    roll = sc.nextInt();
                    if (roll < 1 || roll > n || !isFilled[roll - 1]) {
                        System.out.println("Invalid roll number or mark not added!");
                        break;
                    }
                    System.out.print("Enter new marks: ");
                    marks[roll - 1] = sc.nextInt();
                    System.out.println("Mark updated successfully!");
                    break;

                case 8:
                    System.out.print("Enter roll number to delete mark: ");
                    roll = sc.nextInt();
                    if (roll < 1 || roll > n || !isFilled[roll - 1]) {
                        System.out.println("Invalid roll number!");
                        break;
                    }
                    isFilled[roll - 1] = false;
                    System.out.println("Mark deleted!");
                    break;

                case 9:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}