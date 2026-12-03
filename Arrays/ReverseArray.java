package Arrays;

import java.util.Scanner;

// Reverse an array without using another array
public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number Of elements : ");
        int n = sc.nextInt();
        System.out.println("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        // using swaping of firs and end element
        int start = 0;
        int end = n-1;
        int temp = 0;
        while(start<end){
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("Reversed Array By swapping: ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        
        sc.close();
    }
}
