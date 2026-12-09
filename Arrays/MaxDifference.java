package Arrays;

import java.util.Scanner;

public class MaxDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int MaxDifference =0;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                int Difference = arr[j]-arr[i];

                if(Difference>MaxDifference) {
                MaxDifference = Difference;
            }
            }    
        }
        if(MaxDifference==0){
            System.out.println("No valid Pair found");
        }
        else{
            System.out.println("The max Difference: "+MaxDifference);
        }
        
        

        sc.close();
    }
}
