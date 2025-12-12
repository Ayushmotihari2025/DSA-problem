// Ques no.6 : Write a program to find fibonacci series till a number using iteration and recursion.

import java.util.Scanner;

public class Ques6_FiboSeries  {

    // Recursive function to compute nth Fibonacci number
    public static int fibonacciRecursion(int n) {
        if (n <= 1)
            return n;
        return fibonacciRecursion(n - 1) + fibonacciRecursion(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the limit: ");
        int limit = sc.nextInt();

        System.out.println("\nFibonacci Series using Iteration:");
        int a = 0, b = 1;
        while (a <= limit) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }

        System.out.println("\n\nFibonacci Series using Recursion:");
        int i = 0;
        while (true) {
            int fib = fibonacciRecursion(i);
            if (fib > limit)
                break;
            System.out.print(fib + " ");
            i++;
        }

        sc.close();
    }
}
