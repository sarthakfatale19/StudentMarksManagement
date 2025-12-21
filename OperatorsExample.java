/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Program on operators in Java
 */


import java.util.Scanner;

public class OperatorsExample {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input three integers
        System.out.print("Enter first integer: ");
        int num1 = input.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = input.nextInt();

        System.out.print("Enter third integer: ");
        int num3 = input.nextInt();

        // Calculations
        int sum = num1 + num2 + num3;
        double average = sum / 3.0;  // using 3.0 to get decimal result
        int product = num1 * num2 * num3;

        // Finding smallest and largest
        int smallest = Math.min(num1, Math.min(num2, num3));
        int largest = Math.max(num1, Math.max(num2, num3));

        // Display results
        System.out.println("\nResults:");
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Product = " + product);
        System.out.println("Smallest = " + smallest);
        System.out.println("Largest = " + largest);

        input.close();
    }
}


/* 
   ======================================================= Output ==================================================
  
Enter first integer: 10
Enter second integer: 25
Enter third integer: 5

Results:
Sum = 40
Average = 13.333333333333334
Product = 1250
Smallest = 5
Largest = 25
   
*/