package Arrays;

import java.util.Scanner;

public class printNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Element: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("Enter Numbers: ");
        for(int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("negative Elements are: ");
        for(int i=0; i<n; i++){
            if(arr[i]<0){
                
                System.out.print(arr[i] + " ");
            }
        }
        sc.close();
    }
}
