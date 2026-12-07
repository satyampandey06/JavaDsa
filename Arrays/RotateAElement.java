package Arrays;

// Rotate an Array by One Position to the Right.

import java.util.Scanner;

public class RotateAElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No. of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Array Element: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int temp = arr[n-1];
        
        for(int i=n-1; i>0; i--){  
            arr[i] = arr[i-1];     
        }
        arr[0] = temp;
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
