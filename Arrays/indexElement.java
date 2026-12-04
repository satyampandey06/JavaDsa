package Arrays;

// Find the index of a given element in an array.

import java.util.Scanner;

public class indexElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Elements in array: ");
        int n = sc.nextInt();
        System.out.print("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int index = -1;  // some elements not exist in array then it return
        System.out.print("Enter Element whose index want to find ");
        int target = sc.nextInt();
        for(int i=0; i<n; i++){
            if(target== arr[i]){
                index =i;
                break;
            }
        }
        if(index>-1){
            System.out.println("Index of the element is : "+ index);
        }
        else{
            System.out.println(" Element Not Found");
        }
        
        sc.close();
    }
}
