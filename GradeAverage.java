/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Java program on counter-controlled repetition
 */


import java.util.Scanner;

public class GradeAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int total = 0;           // sum of grades entered
        int grade;               // grade input by user
        int counter = 1;         // number of grades entered so far
        final int NUM_STUDENTS = 10;  // constant for total students

        // Process 10 students using counter-controlled loop
        while (counter <= NUM_STUDENTS) {
            System.out.print("Enter grade for student " + counter + " (0–100): ");
            grade = input.nextInt();

            // Validate grade range
            if (grade >= 0 && grade <= 100) {
                total = total + grade;
                counter++;
            } else {
                System.out.println("Invalid grade! Please enter a value between 0 and 100.");
            }
        }

        // Calculate average
        double average = (double) total / NUM_STUDENTS;

        // Display results
        System.out.println("\nTotal of all " + NUM_STUDENTS + " grades is: " + total);
        System.out.println("Class average is: " + average);

        input.close();
    }
}


/* 
   ==========================================================  Output ========================================================== 
  
Enter grade for student 1 (0–100): 80
Enter grade for student 2 (0–100): 90
Enter grade for student 3 (0–100): 75
Enter grade for student 4 (0–100): 88
Enter grade for student 5 (0–100): 92
Enter grade for student 6 (0–100): 85
Enter grade for student 7 (0–100): 79
Enter grade for student 8 (0–100): 95
Enter grade for student 9 (0–100): 84
Enter grade for student 10 (0–100): 91

Total of all 10 grades is: 859
Class average is: 85.9
   
*/