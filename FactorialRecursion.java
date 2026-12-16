// Factorial Program Using Recursion in Java

import java.util.Scanner;

public class FactorialRecursion {
    static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base condition
        }
        return n * factorial(n - 1); // Recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else if (n > 20) {
            System.out.println("Please enter a number from 0 to 20.");
        } else {
            System.out.println("Factorial of " + n + " is: " + factorial(n));
        }

        sc.close();
    }
}

/*
Sample Output:
Enter a non-negative integer: 5
Factorial of 5 is: 120
*/
