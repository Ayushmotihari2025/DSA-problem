import java.util.Scanner;
public class Ques12_BubbleSort {
    public static void PrintArray(int []arr){
        for(int i=0; i<arr.length; i++){
         System.out.print(arr[i] + " ");
        }
    }
    public static void BubbleSort(int []arr){
        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]>arr[j]){
              int temp = arr[i];
              arr[i] = arr[j];
              arr[j] = temp ;
             }
            }
        }
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int []arr = new int[n];
        System.out.println("Enter " + n + " element");
        for(int i=0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
            BubbleSort(arr);
           PrintArray(arr);
    }
}
