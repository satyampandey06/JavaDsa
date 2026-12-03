package Arrays;

import java.util.Scanner;

// Check whether an array is sorted or not.
public class checkSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int increasing = 1;
        int decreasing = 1;
        for(int i=0; i<n-1; i++){
            if(arr[i]> arr[i+1]){
                increasing = 0;
            }
            if(arr[i]< arr[i+1]){
                decreasing = 0;
            }
        }
        if(increasing==1){
            System.out.println("Sorted in increasing");
        }
        else if(decreasing==1){
            System.out.println("Sorted in decreasing");
        }
        else{
            System.out.println("Unsorted");
        }
        sc.close();
    }
}
