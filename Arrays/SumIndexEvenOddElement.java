package Arrays;

// Sum of Elements at Even and Odd Indices

import java.util.Scanner;

public class SumIndexEvenOddElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        System.out.println("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int sumEvenIndex = 0;
        int sumOddIndex = 0;
        for(int i=0; i<n; i++){
            if(i%2 == 0){
                sumEvenIndex += arr[i];
            }
            else{
                sumOddIndex += arr[i];  
            }
        }

        System.out.println("The Sum Of Even index Element is: "+ sumEvenIndex);
        System.out.println("The Sum Of Odd index Element is: "+ sumOddIndex);
        sc.close();
    }    
}
