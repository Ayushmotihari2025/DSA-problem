// Ques no.7: Write a program to implement Tower of Hanoi problem.
import java.util.Scanner;

public class Ques7_TowerOfHanoi {

   
    public static void solveHanoi(int n, char source, char auxi, char dest) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + source + " to " + dest);
            return;
        }

        solveHanoi(n - 1, source, dest, auxi);

        System.out.println("Move disk " + n + " from " + source + " to " + dest);

        solveHanoi(n - 1, auxi, source, dest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of disks: ");
        int n = sc.nextInt();

        System.out.println("\nSteps to solve Tower of Hanoi:");
        solveHanoi(n, 'A', 'B', 'C'); // A = source, B = auxi, C = dest

        sc.close();
    }
}
