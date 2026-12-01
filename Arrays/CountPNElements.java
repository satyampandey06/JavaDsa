package Arrays;

import java.util.Scanner;

public class CountPNElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        int positveCount = 0;
        int negativeCount = 0;
        System.out.print("Enter The Array Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<n; i++){
            if(arr[i]<0){
                negativeCount+=1;
            }
            if(arr[i]>0){
                positveCount+=1;
            }
        }
        System.out.println("No. of Positive Elements : " + positveCount);
        System.out.println("No. of Negative Elements : " + negativeCount);
        sc.close();
    }
}
