package Arrays;

import java.util.Scanner;

public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        int evenCount = 0;
        int oddCount = 0;
        System.out.print("Enter The Array Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<n; i++){
            if(arr[i]%2==0){
                evenCount+=1;
            }
            else{
                oddCount+=1;
            }
        }
        System.out.println("No. of Even Elements : " + evenCount);
        System.out.println("No. of Odd Elements : " + oddCount);
        sc.close();
    }
}
