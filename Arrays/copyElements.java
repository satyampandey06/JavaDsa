package Arrays;

import java.util.Scanner;

//Copy all elements from one array to another.
public class copyElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number Of elements in the array: ");
        int n = sc.nextInt();
        System.out.println("Enter Elements : ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int [] copyArr = new int[n];
        for(int i=0; i<n; i++){
            copyArr[i] = arr[i];
        }
        System.out.println("Copied Elements for Copied Array: ");
        for(int i=0; i<n; i++){
            System.out.print(copyArr[i] + " ");
        }
        
        sc.close();
    }
}
