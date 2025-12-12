// Ques no.5 : Write a program to find factorial of any number using iteration and recursion.

import java.util.Scanner;

public class Ques5_FactorialOfNumb{

    // Factorial using recursion
    public static long factorialRecursion(int n) {
        if (n == 0 || n == 1)
            return 1;  
        return n * factorialRecursion(n - 1);
    }

    // Factorial using iteration
    public static long factorialIteration(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Factorial using Iteration: " + factorialIteration(num));
        System.out.println("Factorial using Recursion: " + factorialRecursion(num));

        sc.close();
    }
}
