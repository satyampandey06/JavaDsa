package Arrays;
// find the maximum possible sum of a contiguous subarray.
import java.util.Scanner;

public class SumContiguousSubArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int start =0;
        int end =0;
        int sumMax =0;
        for(int i=0; i<n; i++){
            int sum=0;
            for(int j=i; j<n; j++){
                sum = sum+arr[j];

                if(sum>sumMax){
                sumMax = sum;
                start = i;
                end = j;
            }
            } 
        }
        System.out.println("Sub array Gives max Sum : ");
        for(int i=start; i<=end; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
        System.out.println("SumMax :" +sumMax);
        sc.close();
    }
}
