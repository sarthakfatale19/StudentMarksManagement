/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Program on operators in Java
 */


import java.util.Scanner;

public class NumberCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        // Input five numbers
        System.out.println("Enter five numbers:");

        for (int i = 1; i <= 5; i++) {
            System.out.print("Number " + i + ": ");
            int num = input.nextInt();

            // Check the number type
            if (num > 0) {
                positiveCount++;
            } else if (num < 0) {
                negativeCount++;
            } else {
                zeroCount++;
            }
        }

        // Display results
        System.out.println("\nResults:");
        System.out.println("Positive numbers: " + positiveCount);
        System.out.println("Negative numbers: " + negativeCount);
        System.out.println("Zeros: " + zeroCount);

        input.close();
    }
}


/* 
   ==========================================================  Output ========================================================== 
  
Enter five numbers:
Number 1: 3
Number 2: -2
Number 3: 0
Number 4: 8
Number 5: -5

Results:
Positive numbers: 2
Negative numbers: 2
Zeros: 1
   
*/