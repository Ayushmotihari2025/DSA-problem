// Ques no.3: Write a Program to implement addition and multiplication of two 2D arrays

import java.util.Scanner;

public class Ques3_AddMulInArr {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] A = new int[rows][cols];
        int[][] B = new int[rows][cols];

        // Input Matrix A
        System.out.println("Enter elements of Matrix A:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Input Matrix B
        System.out.println("Enter elements of Matrix B:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        //  Matrix Addition 
        int[][] add = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                add[i][j] = A[i][j] + B[i][j];
            }
        }

        //  Matrix Multiplication
        int[][] mul = new int[rows][cols];  

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mul[i][j] = 0;
                for (int k = 0; k < cols; k++) {
                    mul[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Print Results
        System.out.println("\nMatrix Addition:");
        printMatrix(add);

        System.out.println("\nMatrix Multiplication:");
        printMatrix(mul);

        sc.close();
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
