/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Java program on sentinel-controlled repetition 
 */

import java.util.Scanner;

public class ClassAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int total = 0;          // sum of grades entered
        int grade;              // grade input by user
        int count = 0;          // number of grades entered
        double average;         // average of grades

        System.out.println("Enter student grades between 0 and 100.");
        System.out.println("Enter -1 to finish input and calculate average.\n");

        System.out.print("Enter grade (or -1 to quit): ");
        grade = input.nextInt();

        // Sentinel-controlled repetition loop
        while (grade != -1) {
            if (grade >= 0 && grade <= 100) {
                total += grade;   // add grade to total
                count++;          // increase student count
            } else {
                System.out.println("Invalid grade! Please enter a number between 0 and 100.");
            }

            System.out.print("Enter next grade (or -1 to quit): ");
            grade = input.nextInt();
        }

        // Calculate and display average
        if (count != 0) {
            average = (double) total / count;
            System.out.println("\nNumber of students: " + count);
            System.out.println("Total of all grades: " + total);
            System.out.println("Class average: " + average);
        } else {
            System.out.println("\nNo grades were entered.");
        }

        input.close();
    }
}


/* 
   ==========================================================  Output ========================================================== 
  
Enter student grades between 0 and 100.
Enter -1 to finish input and calculate average.

Enter grade (or -1 to quit): 80
Enter next grade (or -1 to quit): 90
Enter next grade (or -1 to quit): 75
Enter next grade (or -1 to quit): 85
Enter next grade (or -1 to quit): -1

Number of students: 4
Total of all grades: 330
Class average: 82.5
   
*/