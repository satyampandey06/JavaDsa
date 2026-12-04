package Arrays;

import java.util.Scanner;

// Print duplicate elements in an array.

public class duplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Elements in array: ");
        int n = sc.nextInt();
        System.out.print("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The Duplicate Elements Are: ");
        for(int i=0; i<n; i++){
            boolean ischecked = false;
            for(int k=0; k<i; k++){
                if(arr[i] == arr[k]){
                    ischecked = true;
                }
            }
            if(ischecked){
                continue;
            }
            else{
                for(int j=i+1; j<n; j++){ 
                    if(arr[i] == arr[j]) {
                        System.out.print(arr[j] + " ");
                        break;
                    }                
            }
            } 
            }  
        sc.close();
    }
}
