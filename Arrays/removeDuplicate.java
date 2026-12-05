package Arrays;

// Remove Duplicate Elements From an Array.

import java.util.Scanner;

public class removeDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        System.out.println("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<n; i++){
            int duplicate = arr[i];
            for(int j=i+1; j<n; j++){
                if(duplicate==arr[j]){
                    for(int k=j; k<n-1; k++){
                        arr[j] = arr[j+1];
                    }
                    j--;
                    n--;
                }
            }
        }
        for(int i=0; i<n; i++){
                System.out.print(arr[i] + " ");
        }
        sc.close();
    }
    
}
