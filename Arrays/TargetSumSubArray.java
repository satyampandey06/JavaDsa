package Arrays;

import java.util.Scanner;

public class TargetSumSubArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter Targeted Sum: ");
        int k = sc.nextInt();
        int start = 0;
        int bigSubArray =0;
        int end =0;
        for(int i=0; i<n; i++){
            int sum = 0;
            for(int j=i; j<n; j++){
                sum+=arr[j];
                int length = j-i+1;

                if(sum==k && length>bigSubArray){
                    bigSubArray = length;
                    start =i;
                    end =j;
                }
            }
        }
        System.out.println("Targetd Sum Found Within : ");
        for(int i=start; i<=end; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println("Sum :"+k);
        sc.close();
    }
}
