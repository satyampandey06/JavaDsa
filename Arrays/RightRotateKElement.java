package Arrays;

import java.util.Scanner;

public class RightRotateKElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("no. of element: ");
        int n = sc .nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter how many Element have to be right rotate: ");
        int k = sc.nextInt();
        if(n<k){
            k = k%n;
        }
        for(int i=0; i<k; i++){
            int temp = arr[n-1];
            for(int j=n-1; j>0; j--){
                arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }
        sc.close();
    }
}
