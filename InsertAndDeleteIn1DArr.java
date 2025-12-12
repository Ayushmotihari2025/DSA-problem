// Question_no.1 : Write a Program to insert and delete an element in 1-D arrays
import java.util.Scanner;
public class InsertAndDeleteIn1DArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int n, pos, value ;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //  INSERTION
        System.out.print("\nEnter position to insert (0 to " + n + "): ");
        pos = sc.nextInt();
        System.out.print("Enter value to insert: ");
        value = sc.nextInt();

        // Shift elements right
        for (int i = n; i > pos; i--) {
            arr[i] = arr[i - 1];
        }
        arr[pos] = value;
        n++;

        // Display after insertion
        System.out.println("\nArray after insertion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        //  DELETION 
        System.out.print("\n\nEnter position to delete (0 to " + (n - 1) + "): ");
        pos = sc.nextInt();

        // Shift elements left
        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        n--;

        System.out.println("\nArray after deletion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
