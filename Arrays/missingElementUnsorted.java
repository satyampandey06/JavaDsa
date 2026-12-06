package Arrays;

import java.util.Scanner;

public class missingElementUnsorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number Of Elemenys in the Array: ");
        int n = sc.nextInt();
        int N = n+1;
        int sumExpected = (N*(N+1))/2;
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int sumActual = 0;
        for(int i=0; i<n; i++){
            sumActual += arr[i];
        }
        int missingElement = sumExpected - sumActual ;

        System.out.println("missing Element is : "+ missingElement);

        sc.close();
    }
}
