package Arrays;

import java.util.Scanner;

// Find the Missing Number in an Array(sorted) 1 to N.
public class missingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        System.out.println("Enter Elements: ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int num = 1;
        int flag =0;
        for(int i=0; i<n; i++){
            if(arr[i]==num){
                num++;
            }
            else{
                flag =1;
                break;
            }
        }
        if(flag == 1){
            System.out.println(num + " is missing ");
        }
        if(num == n + 1){
            System.out.println("No missing number found");
        }
        sc.close();
    }
}
