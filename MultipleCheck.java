/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Program on operators in Java
 */


import java.util.Scanner;

public class MultipleCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input two integers
        System.out.print("Enter the first integer: ");
        int num1 = input.nextInt();

        System.out.print("Enter the second integer: ");
        int num2 = input.nextInt();

        // Check if first number is a multiple of the second
        if (num2 != 0) { // To avoid division by zero
            if (num1 % num2 == 0) {
                System.out.println(num1 + " is a multiple of " + num2);
            } else {
                System.out.println(num1 + " is not a multiple of " + num2);
            }
        } else {
            System.out.println("Division by zero is not allowed.");
        }

        input.close();
    }
}


/* 
   ==========================================================  Output ========================================================== 
  
Enter the first integer: 12
Enter the second integer: 4
12 is a multiple of 4

Or

Enter the first integer: 10
Enter the second integer: 3
10 is not a multiple of 3
   
*/