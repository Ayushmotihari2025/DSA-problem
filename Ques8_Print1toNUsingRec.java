// Ques no.8: You are given an integer n. You have to print all numbers from 1 to n using recursion only.
import java.util.Scanner;
public class Ques8_Print1toNUsingRec {
  public static void PrintNumber(int n){
    // Base case 
    if(n==1){
    System.out.println(1);
    return ;
    }
    // Recursive and self work
   PrintNumber(n-1);
   System.out.println(n);
   
  }
  public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number:");
    int n = sc.nextInt();
     PrintNumber(n);
  }
}
